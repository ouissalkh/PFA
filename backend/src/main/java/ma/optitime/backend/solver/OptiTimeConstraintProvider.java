package ma.optitime.backend.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.Constraint;
import ai.timefold.solver.core.api.score.stream.ConstraintCollectors;
import ai.timefold.solver.core.api.score.stream.ConstraintFactory;
import ai.timefold.solver.core.api.score.stream.ConstraintProvider;
import ai.timefold.solver.core.api.score.stream.Joiners;
import ma.optitime.backend.entity.Session;

import java.time.LocalTime;

public class OptiTimeConstraintProvider implements ConstraintProvider {


    //  hard 1 : same group at same creneau

    private Constraint groupDirectConflict(ConstraintFactory factory) {
        return factory.forEachUniquePair(
                        Session.class,
                        Joiners.equal(Session::getTimeSlot)
                )
                .filter((s1, s2) ->
                        s1.getTimeSlot() != null
                                && s1.getGroups() != null
                                && s2.getGroups() != null
                                && s1.getGroups().stream()
                                .anyMatch(g -> s2.getGroups().contains(g))
                )
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Group direct conflict");
    }


    /*hard 2 : group parent et children  at the same creneau*/

    private Constraint groupParentChildConflict(ConstraintFactory factory) {
        return factory.forEachUniquePair(
                        Session.class,
                        Joiners.equal(Session::getTimeSlot)
                )
                .filter((s1, s2) ->
                        s1.getTimeSlot() != null
                                && s1.getGroups() != null
                                && s2.getGroups() != null
                                && s1.getGroups().stream().anyMatch(g1 ->
                                s2.getGroups().stream().anyMatch(g2 ->
                                        (g1.getParentGroup() != null
                                                && g1.getParentGroup().getId()
                                                .equals(g2.getId()))
                                                ||
                                                (g2.getParentGroup() != null
                                                        && g2.getParentGroup().getId()
                                                        .equals(g1.getId()))
                                )
                        )
                )
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Group parent-child conflict");
    }


    /* soft 1 : max 3 courses per day per group */

    private Constraint maxThreeCoursesPerDayPerGroup(ConstraintFactory factory) {
        return factory.forEach(Session.class)
                .filter(s ->
                        s.getTimeSlot() != null
                                && s.getGroups() != null
                                && !s.getGroups().isEmpty()
                )
                .flattenLast(Session::getGroups)
                .groupBy(
                        (session, group) -> group,
                        (session, group) -> session.getTimeSlot().getDay(),
                        ConstraintCollectors.count()
                )
                .filter((group, day, count) -> count > 3)
                .penalize(HardSoftScore.ONE_SOFT,
                        (group, day, count) -> count - 3
                )
                .asConstraint("Max 3 courses per day per group");
    }


    /* soft 2 — avoid courses at 16h00 */

    private Constraint avoidLateCoursesForGroup(ConstraintFactory factory) {
        return factory.forEach(Session.class)
                .filter(s ->
                        s.getTimeSlot() != null
                                && s.getGroups() != null
                                && !s.getGroups().isEmpty()
                                && !s.getTimeSlot().getStartTime()
                                .isBefore(LocalTime.of(16, 0))
                )
                .penalize(HardSoftScore.ONE_SOFT)
                .asConstraint("Avoid late courses for group");
    }


    //  soft 3 — sous-groups sibiling in the same day for the msame subject


    private Constraint siblingGroupsSameDayForSameSubject(ConstraintFactory factory) {
        return factory.forEachUniquePair(
                        Session.class,
                        Joiners.equal(s -> s.getSubject().getId()),
                        Joiners.equal(Session::getType)
                )
                .filter((s1, s2) ->
                        s1.getTimeSlot() != null
                                && s2.getTimeSlot() != null
                                && s1.getGroups() != null
                                && s2.getGroups() != null
                                && s1.getGroups().stream().anyMatch(g1 ->
                                s2.getGroups().stream().anyMatch(g2 ->
                                        g1.getParentGroup() != null
                                                && g2.getParentGroup() != null
                                                && g1.getParentGroup().getId()
                                                .equals(g2.getParentGroup().getId())
                                                && !g1.getId().equals(g2.getId())
                                )
                        )
                                && !s1.getTimeSlot().getDay()
                                .equals(s2.getTimeSlot().getDay())
                )
                .penalize(HardSoftScore.ONE_SOFT)
                .asConstraint("Sibling groups same day for same subject");
    }


    /*  soft 4 —avoid gaps between courses
      Créneaux : 08-10 / 10-12 / PAUSE / 14-16 / 16-18 */

    private Constraint avoidGapsForGroup(ConstraintFactory factory) {
        return factory.forEachUniquePair(
                        Session.class,
                        Joiners.equal(s -> s.getTimeSlot().getDay())
                )
                .filter((s1, s2) ->
                        s1.getTimeSlot() != null
                                && s2.getTimeSlot() != null
                                && s1.getGroups() != null
                                && s2.getGroups() != null
                                && s1.getGroups().stream()
                                .anyMatch(g -> s2.getGroups().contains(g))
                                && hasGapBetween(s1, s2)
                )
                .penalize(HardSoftScore.ONE_SOFT)
                .asConstraint("Avoid gaps between courses for group");
    }

    private boolean hasGapBetween(Session s1, Session s2) {
        LocalTime start1 = s1.getTimeSlot().getStartTime();
        LocalTime start2 = s2.getTimeSlot().getStartTime();

        LocalTime early = start1.isBefore(start2) ? start1 : start2;
        LocalTime late  = start1.isBefore(start2) ? start2 : start1;

        // pause déjeuner 10h→14h = pas un trou
        if (early.equals(LocalTime.of(10, 0))
                && late.equals(LocalTime.of(14, 0))) {
            return false;
        }

        // gap if the next time slot does not start
        // immediately after the end of the first (each slot = 2h)
        LocalTime endOfEarly = early.plusHours(2);
        return !endOfEarly.equals(late);
    }


    //  POINT D'ENTRÉE

    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[]{
                groupDirectConflict(constraintFactory),
                groupParentChildConflict(constraintFactory),
                maxThreeCoursesPerDayPerGroup(constraintFactory),
                avoidLateCoursesForGroup(constraintFactory),
                siblingGroupsSameDayForSameSubject(constraintFactory),
                avoidGapsForGroup(constraintFactory)
        };
    }
}