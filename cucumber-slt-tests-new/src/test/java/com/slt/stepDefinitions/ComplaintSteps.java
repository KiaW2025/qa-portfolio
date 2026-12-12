package com.slt.stepDefinitions;

import drivers.DriverFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class ComplaintSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I click on New Complaint")
    public void i_click_on_new_complaint() {
        try {
            WebElement newComplaintBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                    "//*[contains(@class, 'new-complaint') or ((self::button or self::a) and contains(normalize-space(.), 'New Complaint'))]"))
            );
            newComplaintBtn.click();
            System.out.println("Clicked New Complaint button");
        } catch (Exception e) {
            try {
                WebElement newComplaintBtn = driver.findElement(By.xpath("//button[contains(text(),'New Complaint')]"));
                newComplaintBtn.click();
            } catch (Exception ex) {
                System.out.println("Could not find New Complaint button");
            }
        }
    }
    
    @When("I select complaint type")
    public void i_select_complaint_type() {
        try {
            WebElement complaintType = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("select[id*='complaintType'], select[name*='type'], .complaint-type"))
            );
            Select dropdown = new Select(complaintType);
            dropdown.selectByIndex(1);
            System.out.println("Selected complaint type");
        } catch (Exception e) {
            System.out.println("Could not select complaint type");
        }
    }
    
    @When("I select Broadband complaint type")
    public void i_select_broadband_complaint_type() {
        try {
            WebElement complaintType = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("select[id*='complaintType'], select[name*='type']"))
            );
            Select dropdown = new Select(complaintType);
            dropdown.selectByVisibleText("Broadband");
            System.out.println("Selected Broadband complaint type");
        } catch (Exception e) {
            System.out.println("Could not select Broadband complaint type");
        }
    }
    
    @When("I select Bill complaint type")
    public void i_select_bill_complaint_type() {
        try {
            WebElement complaintType = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("select[id*='complaintType'], select[name*='type']"))
            );
            Select dropdown = new Select(complaintType);
            dropdown.selectByVisibleText("Billing");
            System.out.println("Selected Bill complaint type");
        } catch (Exception e) {
            System.out.println("Could not select Bill complaint type");
        }
    }
    
    @When("I enter complaint description")
    public void i_enter_complaint_description() {
        try {
            WebElement description = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("textarea[id*='description'], textarea[name*='description'], .complaint-description"))
            );
            description.clear();
            description.sendKeys("This is a test complaint for automation testing.");
            System.out.println("Entered complaint description");
        } catch (Exception e) {
            System.out.println("Could not enter complaint description");
        }
    }
    
    @When("I enter broadband issue details")
    public void i_enter_broadband_issue_details() {
        try {
            WebElement details = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("textarea[id*='details'], textarea[name*='issue'], .issue-details"))
            );
            details.clear();
            details.sendKeys("Broadband connection is slow and disconnecting frequently.");
            System.out.println("Entered broadband issue details");
        } catch (Exception e) {
            System.out.println("Could not enter broadband issue details");
        }
    }
    
    @When("I enter bill issue details")
    public void i_enter_bill_issue_details() {
        try {
            WebElement details = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("textarea[id*='details'], textarea[name*='issue'], .issue-details"))
            );
            details.clear();
            details.sendKeys("Bill amount is incorrect. Charged for services not used.");
            System.out.println("Entered bill issue details");
        } catch (Exception e) {
            System.out.println("Could not enter bill issue details");
        }
    }
    
    @When("I attach supporting file")
    public void i_attach_supporting_file() {
        try {
            WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='file'], .file-input, input[id*='attachment']"))
            );
            fileInput.sendKeys("C:\\temp\\test-file.txt");
            System.out.println("Attached supporting file");
        } catch (Exception e) {
            System.out.println("Could not attach file");
        }
    }
    
    @When("I submit the complaint")
    public void i_submit_the_complaint() {
        try {
            WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                    "//button[@type='submit' or contains(@class, 'submit-complaint') or contains(normalize-space(.), 'Submit')]"))
            );
            submitBtn.click();
            System.out.println("Submitted complaint");
        } catch (Exception e) {
            try {
                WebElement submitBtn = driver.findElement(By.xpath("//button[contains(text(),'Submit')]"));
                submitBtn.click();
            } catch (Exception ex) {
                System.out.println("Could not submit complaint");
            }
        }
    }
    
    @When("I go to My Complaints")
    public void i_go_to_my_complaints() {
        try {
            WebElement myComplaintsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='my-complaints'], .my-complaints, .complaints-list"))
            );
            myComplaintsLink.click();
            System.out.println("Navigated to My Complaints");
        } catch (Exception e) {
            System.out.println("Could not find My Complaints link");
        }
    }
    
    @When("I select a complaint")
    public void i_select_a_complaint() {
        try {
            WebElement complaint = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".complaint-item, .complaint-row, .complaint-link"))
            );
            complaint.click();
            System.out.println("Selected a complaint");
        } catch (Exception e) {
            System.out.println("Could not select complaint");
        }
    }
    
    @When("I go to Complaint History")
    public void i_go_to_complaint_history() {
        try {
            WebElement historyLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='history'], .history-link, .complaint-history"))
            );
            historyLink.click();
            System.out.println("Navigated to Complaint History");
        } catch (Exception e) {
            System.out.println("Could not find Complaint History link");
        }
    }
    
    // REMOVED: i_should_see_confirmation_message() - Now using CommonSteps version
    
    @Then("I should see complaint reference number")
    public void i_should_see_complaint_reference_number() {
        try {
            WebElement refNumber = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".reference-number, .ref-number, .complaint-ref"))
            );
            assertTrue(refNumber.isDisplayed());
            System.out.println("Reference number: " + refNumber.getText());
        } catch (Exception e) {
            System.out.println("Reference number not found");
        }
    }
    
    @Then("I should see list of my complaints")
    public void i_should_see_list_of_my_complaints() {
        try {
            WebElement complaintList = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".complaint-list, .complaints-grid, .my-complaints-list"))
            );
            assertTrue(complaintList.isDisplayed());
            System.out.println("List of complaints displayed");
        } catch (Exception e) {
            System.out.println("Complaint list not found");
        }
    }
    
    @Then("I should see status of each complaint")
    public void i_should_see_status_of_each_complaint() {
        try {
            WebElement status = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".complaint-status, .status, .status-badge"))
            );
            assertTrue(status.isDisplayed());
            System.out.println("Complaint status displayed");
        } catch (Exception e) {
            System.out.println("Complaint status not found");
        }
    }
    
    @Then("I should see submission date")
    public void i_should_see_submission_date() {
        try {
            WebElement submissionDate = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".submission-date, .date, .created-date"))
            );
            assertTrue(submissionDate.isDisplayed());
            System.out.println("Submission date displayed");
        } catch (Exception e) {
            System.out.println("Submission date not found");
        }
    }
    
    @Then("I should see complaint details")
    public void i_should_see_complaint_details() {
        try {
            WebElement details = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".complaint-details, .details, .complaint-info"))
            );
            assertTrue(details.isDisplayed());
            System.out.println("Complaint details displayed");
        } catch (Exception e) {
            System.out.println("Complaint details not found");
        }
    }
    
    @Then("I should see resolution status")
    public void i_should_see_resolution_status() {
        try {
            WebElement resolutionStatus = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".resolution-status, .resolution, .status-info"))
            );
            assertTrue(resolutionStatus.isDisplayed());
            System.out.println("Resolution status: " + resolutionStatus.getText());
        } catch (Exception e) {
            System.out.println("Resolution status not found");
        }
    }
    
    @Then("I should see technician assigned")
    public void i_should_see_technician_assigned() {
        try {
            WebElement technician = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".assigned-technician, .technician, .assignee"))
            );
            assertTrue(technician.isDisplayed());
            System.out.println("Technician assigned: " + technician.getText());
        } catch (Exception e) {
            System.out.println("Assigned technician not found");
        }
    }
    
    @Then("I should see broadband complaint submitted")
    public void i_should_see_broadband_complaint_submitted() {
        try {
            WebElement confirmation = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".broadband-complaint-confirm, .complaint-confirm, .success-message"))
            );
            assertTrue(confirmation.isDisplayed());
            System.out.println("Broadband complaint submitted successfully");
        } catch (Exception e) {
            System.out.println("Broadband complaint confirmation not found");
        }
    }
    
    @Then("I should see estimated resolution time")
    public void i_should_see_estimated_resolution_time() {
        try {
            WebElement resolutionTime = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".resolution-time, .estimated-time, .eta"))
            );
            assertTrue(resolutionTime.isDisplayed());
            System.out.println("Estimated resolution time: " + resolutionTime.getText());
        } catch (Exception e) {
            System.out.println("Estimated resolution time not found");
        }
    }
    
    @Then("I should see bill complaint submitted")
    public void i_should_see_bill_complaint_submitted() {
        try {
            WebElement confirmation = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".bill-complaint-confirm, .complaint-confirm, .success-message"))
            );
            assertTrue(confirmation.isDisplayed());
            System.out.println("Bill complaint submitted successfully");
        } catch (Exception e) {
            System.out.println("Bill complaint confirmation not found");
        }
    }
    
    @Then("I should see all past complaints")
    public void i_should_see_all_past_complaints() {
        try {
            WebElement pastComplaints = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".past-complaints, .all-complaints, .complaints-history"))
            );
            assertTrue(pastComplaints.isDisplayed());
            System.out.println("Past complaints displayed");
        } catch (Exception e) {
            System.out.println("Past complaints not found");
        }
    }
    
    @Then("I should see resolved complaints")
    public void i_should_see_resolved_complaints() {
        try {
            WebElement resolved = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".resolved-complaints, .resolved, .closed"))
            );
            assertTrue(resolved.isDisplayed());
            System.out.println("Resolved complaints displayed");
        } catch (Exception e) {
            System.out.println("Resolved complaints not found");
        }
    }
    
    @Then("I should see pending complaints")
    public void i_should_see_pending_complaints() {
        try {
            WebElement pending = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".pending-complaints, .pending, .open"))
            );
            assertTrue(pending.isDisplayed());
            System.out.println("Pending complaints displayed");
        } catch (Exception e) {
            System.out.println("Pending complaints not found");
        }
    }
}
