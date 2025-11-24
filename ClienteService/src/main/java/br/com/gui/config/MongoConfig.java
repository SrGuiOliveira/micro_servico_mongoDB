/**
 * 
 */
package br.com.gui.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * @author gui.oliveira
 *
 */
@Configuration
@EnableMongoRepositories(basePackages = "br.com.gui.repository")
public class MongoConfig {

}
