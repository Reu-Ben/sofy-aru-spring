package com.softmelon.sofy.configuration;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.ehcache.EhCacheCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import net.sf.ehcache.config.CacheConfiguration;

//@Configuration
//@EnableCaching
//@ComponentScan("com.softmelon.sofy") // Replace with your base package
public class CacheConfig {

	@Bean
	public CacheManager cacheManager() {
		EhCacheCacheManager cacheManager = new EhCacheCacheManager();
		cacheManager.setCacheManager(ehCacheManager());
		return cacheManager;
	}

	@Bean
	public net.sf.ehcache.CacheManager ehCacheManager() {
		return net.sf.ehcache.CacheManager.newInstance();
	}

	@Bean
	public CacheConfiguration getEhCacheConfiguration() {
		CacheConfiguration cacheConfig = new CacheConfiguration();
		cacheConfig.setName("projectCardsCache");
		cacheConfig.setMaxEntriesLocalHeap(1000); // Adjust cache settings as needed
		// Configure other cache properties here
		return cacheConfig;
	}
}
