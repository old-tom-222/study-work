package com.example.demo.controller;

import com.example.demo.model.Job;
import com.example.demo.repository.JobRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class JobController {
    private final JobRepository jobRepository;

    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/jobs";
    }

    // 列表 + 关键字筛选
    @GetMapping("/jobs")
    public String listJobs(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Job> jobs;
        if (keyword != null && !keyword.trim().isEmpty()) {
            jobs = jobRepository.findByCompanyNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrSalaryContainingIgnoreCaseOrRequirementsContainingIgnoreCase(
                    keyword, keyword, keyword, keyword);
        } else {
            jobs = jobRepository.findAll();
        }
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        return "jobs/list";
    }

    // 进入新增页面
    @GetMapping("/jobs/new")
    public String newJob(Model model) {
        model.addAttribute("job", new Job());
        model.addAttribute("formTitle", "添加岗位");
        model.addAttribute("formAction", "/jobs");
        return "jobs/form";
    }

    // 保存新增
    @PostMapping("/jobs")
    public String createJob(@ModelAttribute Job job) {
        jobRepository.save(job);
        return "redirect:/jobs";
    }

    // 进入编辑页面
    @GetMapping("/jobs/{id}/edit")
    public String editJob(@PathVariable Long id, Model model) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("岗位不存在: " + id));
        model.addAttribute("job", job);
        model.addAttribute("formTitle", "编辑岗位");
        model.addAttribute("formAction", "/jobs/" + id + "/update");
        return "jobs/form";
    }

    // 提交编辑
    @PostMapping("/jobs/{id}/update")
    public String updateJob(@PathVariable Long id, @ModelAttribute Job updated) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("岗位不存在: " + id));
        job.setCompanyName(updated.getCompanyName());
        job.setJobTitle(updated.getJobTitle());
        job.setSalary(updated.getSalary());
        job.setRequirements(updated.getRequirements());
        jobRepository.save(job);
        return "redirect:/jobs";
    }

    // 删除岗位
    @PostMapping("/jobs/{id}/delete")
    public String deleteJob(@PathVariable Long id) {
        jobRepository.deleteById(id);
        return "redirect:/jobs";
    }
}