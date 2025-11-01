/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.BeansException
 *  org.springframework.beans.TypeConverter
 *  org.springframework.beans.factory.annotation.Qualifier
 *  org.springframework.beans.factory.annotation.QualifierAnnotationAutowireCandidateResolver
 *  org.springframework.beans.factory.config.BeanDefinitionHolder
 *  org.springframework.beans.factory.config.BeanFactoryPostProcessor
 *  org.springframework.beans.factory.config.ConfigurableListableBeanFactory
 *  org.springframework.beans.factory.support.AutowireCandidateResolver
 *  org.springframework.beans.factory.support.DefaultListableBeanFactory
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.annotations;

import java.lang.annotation.Annotation;
import org.springframework.beans.BeansException;
import org.springframework.beans.TypeConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.QualifierAnnotationAutowireCandidateResolver;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.AutowireCandidateResolver;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.stereotype.Component;

@Component
public class AutowireCandidateResolverConfigurer
implements BeanFactoryPostProcessor {
    public void postProcessBeanFactory(ConfigurableListableBeanFactory configurableListableBeanFactory) throws BeansException {
        DefaultListableBeanFactory bf = (DefaultListableBeanFactory)configurableListableBeanFactory;
        bf.setAutowireCandidateResolver((AutowireCandidateResolver)new EnvironmentAwareQualifierAnnotationAutowireCandidateResolver());
    }

    private static class EnvironmentAwareQualifierAnnotationAutowireCandidateResolver
    extends QualifierAnnotationAutowireCandidateResolver {
        private EnvironmentAwareQualifierAnnotationAutowireCandidateResolver() {
        }

        protected boolean checkQualifier(BeanDefinitionHolder bdHolder, Annotation annotation, TypeConverter typeConverter) {
            Qualifier qualifier;
            if (annotation instanceof Qualifier && (qualifier = (Qualifier)annotation).value().startsWith("${") && qualifier.value().endsWith("}")) {
                DefaultListableBeanFactory bf = (DefaultListableBeanFactory)this.getBeanFactory();
                ResolvedQualifier resolvedQualifier = new ResolvedQualifier(bf.resolveEmbeddedValue(qualifier.value()));
                return super.checkQualifier(bdHolder, (Annotation)((Object)resolvedQualifier), typeConverter);
            }
            return super.checkQualifier(bdHolder, annotation, typeConverter);
        }

        private static class ResolvedQualifier
        implements Qualifier {
            private final String value;

            ResolvedQualifier(String value) {
                this.value = value;
            }

            public String value() {
                return this.value;
            }

            public Class<? extends Annotation> annotationType() {
                return Qualifier.class;
            }
        }
    }
}

