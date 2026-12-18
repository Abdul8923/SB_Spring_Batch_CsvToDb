package in.ashokit.config;
import in.ashokit.entity.Customer;
import in.ashokit.repository.CustomerRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class CSVBatchConfig {

    @Autowired
    private CustomerRepository customerRepository;

    // 1.Item Reader {Read data from csv file}
    @Bean
    public FlatFileItemReader<Customer>  reader(){
        return new FlatFileItemReaderBuilder<Customer>()
                .name("customer")
                .resource(new ClassPathResource("customers.csv")) //csv file location
                .linesToSkip(1) //skip 1st line
                .delimited() // read comma separated values
                .names(    // col names in order
                        "id",
                        "userId",
                        "firstName",
                        "lastName",
                        "sex",
                        "email",
                        "phone",
                        "jobTitle"
                )
                .fieldSetMapper(fieldSet -> new Customer(
                        fieldSet.readLong("id"),
                        fieldSet.readString("userId"),
                        fieldSet.readString("firstName"),
                        fieldSet.readString("lastName"),
                        fieldSet.readString("sex"),
                        fieldSet.readString("email"),
                        fieldSet.readString("phone"),
                        fieldSet.readString("jobTitle")

                )) // convert each csv row to customer object
                .build();
    }

    // 2.Item processor
    @Bean
    public CustomerProcessor CustomerProcessor(){
        //logic
        return new CustomerProcessor();
    }

    // 3.Item Writer
    public RepositoryItemWriter<Customer> customerWriter(){
        RepositoryItemWriter<Customer> repositoryWriter
                =new RepositoryItemWriter<>();
        repositoryWriter.setRepository(customerRepository);
        repositoryWriter.setMethodName("save");
        return repositoryWriter;

    }
    // 4. create Step
    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager){
        return new StepBuilder("Step-1",jobRepository)
                .<Customer,Customer>chunk(10,transactionManager)
                .reader(reader())
                .processor(CustomerProcessor())
                .writer(customerWriter())
                .build();

    }
    // 5. create Job
    @Bean
    public Job job(JobRepository jobRepository,
                   Step step1){
        return new JobBuilder("Customer-job",jobRepository)
                .start(step1)
                .build();
    }


}

