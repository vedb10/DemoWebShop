package com.CaseStudy1;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Ved Bhosle\\eclipse-workspace\\Testing\\Testing\\src\\test\\resources\\Feature\\CaseStudy.feature",
glue = "com.CaseStudy.UrbanCompany1",plugin = "json:target/cucumber.json")
public class RunnerClass {

}
