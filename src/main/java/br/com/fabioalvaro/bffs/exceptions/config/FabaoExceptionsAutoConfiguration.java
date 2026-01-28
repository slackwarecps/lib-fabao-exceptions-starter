package br.com.fabioalvaro.bffs.exceptions.config;

import br.com.fabioalvaro.bffs.exceptions.annotation.GestaoDeExcecao;
import br.com.fabioalvaro.bffs.exceptions.handler.FabaoGlobalExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnBean(annotation = GestaoDeExcecao.class)
public class FabaoExceptionsAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public FabaoGlobalExceptionHandler fabaoGlobalExceptionHandler() {
        return new FabaoGlobalExceptionHandler();
    }
}
