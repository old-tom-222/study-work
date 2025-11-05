package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 企业名称
    @Column(nullable = false)
    private String companyName;

    // 岗位名称
    @Column(nullable = false)
    private String jobTitle;

    // 薪资（为简化，使用字符串，可填范围或备注）
    @Column(nullable = true)
    private String salary;

    // 具体要求
    @Column(columnDefinition = "TEXT")
    private String requirements;

    public Job() {}

    public Job(String companyName, String jobTitle, String salary, String requirements) {
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.salary = salary;
        this.requirements = requirements;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
}