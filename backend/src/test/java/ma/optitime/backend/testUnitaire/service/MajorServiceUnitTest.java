package ma.optitime.backend.testUnitaire.service;

import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Departement;
import ma.optitime.backend.entity.Major;
import ma.optitime.backend.exception.MajorNotFoundException;
import ma.optitime.backend.mapper.MajorMapper;
import ma.optitime.backend.repository.DepartementRepository;
import ma.optitime.backend.repository.MajorRepository;
import ma.optitime.backend.service.MajorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) //to use Mockito for this test
public class MajorServiceUnitTest {

    //---------Mocks-----------
    //fake MajorRepository no real database connection
    @Mock
    private MajorRepository majorRepository;

    //Fake mapper controls what toResponse() returns
    @Mock
    private MajorMapper majorMapper;

    //Fake DepartementRepository needed in create() and updateMajor()
    @Mock
    private DepartementRepository departementRepository;

    //Real service but with fake mocks injecte=d by Mockito
    @InjectMocks
    private MajorService majorService;

    //--------------data for test-----------------
    private MajorRequest majorRequest;
    private MajorResponse majorResposne;
    private Departement departement;
    private Major major;


    //--------------Run before each test-----------------
    //initialize fresh test data so tests don't affect each other
    @BeforeEach
    void setUp(){

        //Test departement
        //Required because Major has a mandatory @ManyToOne relation to Departement
        departement = Departement.builder()
                .name("Computer Science")
                .code("CS")
                .build();
        departement.setId(1L);

        //Test Major entity
        //Simulates what the database would return
        major = Major.builder()
                .name("Computer Science")
                .code("GI")
                .departement(departement)
                .build();
        major.setId(1L);

        //create a MajorRequest for test
        majorRequest = new MajorRequest(
                "Computer Science"
                , "GI"
                ,1L);

        //create a MajorResponse for test
        majorResposne = new MajorResponse(
                1L,
                "Computer Science"
                , "GI"
                ,"Science");

    }
    //--------------test 1: getAll_shouldReturnListOfMajors-----------------
    //verifies that the list of all majors is returned correctly
    //struture :
    //Arrange:préparer les mockes(when)
    //Act : appeler la methode testée
    //Assert : verifier le resultat

    @Test
    void shouldReturnListOfMajorsWhenExists(){
        //ARRANGE : configure mock behavior
        when(majorRepository.findAll()).thenReturn(List.of(major));
        when(majorMapper.toResponse(major)).thenReturn(majorResposne);

        //Act : call the real service method
        List<MajorResponse> result = majorService.getAllMajors();

        //Assert : verify the result
        //MajorResponse is a record -> use name() not getName()
        //verify that the list contains 1 element
        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0).name())
                .isEqualTo("Computer Science");
        assertThat(result.get(0).code())
                .isEqualTo("GI");
        assertThat(result.get(0).departementName()).isEqualTo("Science");


        // Vérifier thet findAll() was called exactly once
        // Si le Service oublie d'appeler findAll() → ECHEC
        verify(majorRepository, times(1)).findAll();
    }

    //====================================================================
    //test 2 : getMjorResponseById() - id exists
    //verifies that the correct Major is returned when id exists
    @Test
    void shouldReturnMajorWhenExists(){

        //ARRANGE
        //optionnal.of(major)="database found something"
        when(majorRepository.findById(1L))
            .thenReturn(Optional.of(major));
        when(majorMapper.toResponse(major))
            .thenReturn(majorResposne);

        //ACT
        MajorResponse result = majorService.getMajorResponseById(1L);

        //Assert
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Computer Science");
        assertThat(result.code()).isEqualTo("GI");
        assertThat(result.departementName()).isEqualTo("Science");
    }

    //Test 3:getMajorReponseById() - id does not exist
    //verifies that an axception is thrown when id is unknown
    @Test
    void shouldReturnMajorWhenNotFound(){

        //ARRANGE
        //optionnal.empty() = "database found nothing"
        when(majorRepository.findById(99L))
        .thenReturn(Optional.empty());

        //ACT + Assert
        //assertThatThrowBy expects an exception to be thrown
        assertThatThrownBy(
                () -> majorService.getMajorResponseById(99L)
        )
        //Verify it is the correct exception type
                .isInstanceOf(MajorNotFoundException.class);
    }

    //Test 4 : create()
    //verifies that a Major is correctly created and saved
    @Test
    void shouldCreateAndReturnMajorWhenDepartementExists() {

        //ARRANGE
        //create() first looks up the depatement by id
        when(departementRepository.findById(1L))
                .thenReturn(Optional.of(departement));

        //any(Major.class) because the service builds a new Major
        //using builder - it's not the same object as our "major"
        when(majorRepository.save(any(Major.class)))
            .thenReturn(major);
        when(majorMapper.toResponse(major))
                .thenReturn(majorResposne);

        // ACT
        MajorResponse result = majorService.create(majorRequest);

        // ASSERT
        assertThat(result.name()).isEqualTo("Computer Science");
        assertThat(result.code()).isEqualTo("GI");
        assertThat(result.departementName()).isEqualTo("Science");

        // Verify that save() was called — data must be persisted
        verify(majorRepository, times(1)).save(any(Major.class));
    }

    /*TEST FOR UPDATE*/
    @Test
    void shouldUpdateMajorWhenDepartementExists(){
        //ARRANGE
        when(majorRepository.findById(1L)).thenReturn(Optional.of(major));
        when(departementRepository.findById(1L)).thenReturn(Optional.of(departement));
        when(majorRepository.save(major)).thenReturn(null);
        when(majorMapper.toResponse(major)).thenReturn(majorResposne);

        //ACT
        MajorResponse result = majorService.updateMajor(1L, majorRequest);

        //ASSERT
        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Computer Science");
        verify(majorRepository, times(1)).save(major);
    }

}
