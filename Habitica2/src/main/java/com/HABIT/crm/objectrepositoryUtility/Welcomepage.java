package com.HABIT.crm.objectrepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Welcomepage {

	WebDriver driver;

	// Constructor
	public Welcomepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[text()= ' Add Task ']")
	private WebElement AddTaskButton;

	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement SearchTextField;

	public WebElement getSearchTextField() {
		return SearchTextField;

	}

	@FindBy(xpath = "//div[@class='sortable-tasks']/descendant :: h3[@class='task-title markdown']")
	private List<WebElement> HabitsOptions;

	public List<WebElement> getHabitsOption() {
		return HabitsOptions;
	}

	@FindBy(xpath = "//div[@class='task-label ml-2' and contains (text(),'Habit ')]")
	private WebElement HabitOption;

	@FindBy(xpath = "//div[@class='task-label ml-2' and contains(text(),'Daily')]")
	private WebElement DailyOption;

	@FindBy(xpath = "//div[@class='tasks-column col-lg-3 col-md-6 habit']")
	private WebElement HabitBlock;

	public WebElement getHabitBlock() {
		return HabitBlock;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getHabitOption() {
		return HabitOption;
	}

	public WebElement getDailyOption() {
		return DailyOption;
	}

	public WebElement getToDoOption() {
		return ToDoOption;
	}

	public WebElement getRewardOption() {
		return RewardOption;
	}

	@FindBy(xpath = "//div[@class='task-label ml-2' and contains (text(),'To Do')]")
	private WebElement ToDoOption;

	@FindBy(xpath = "//div[@class='task-label ml-2' and contains(text(),'Reward')]")
	private WebElement RewardOption;

	@FindBy(xpath = "//h2[text()=' Dailies ']/following-sibling::div/div[text()=' All ']")
	private WebElement DailiesLink;

	public WebElement getDailiesLink() {
		return DailiesLink;
	}

	@FindBy(xpath = "//div[@class='task-control daily-todo-control task-neutral-control-inner-daily-todo']")
	private WebElement ToDoSelectCheckBox;

	@FindBy(xpath = "//div[@class='d-flex justify-content-between']/descendant ::h3")
	private WebElement ToDotaskCompleted;

	@FindBy(xpath = "//div[text()=' Active ']")
	private WebElement ActiveLink;

	public WebElement getToDotaskCompleted() {
		return ToDotaskCompleted;
	}

	public WebElement getActiveLink() {
		return ActiveLink;
	}

	public WebElement getToDoSelectCheckBox() {
		return ToDoSelectCheckBox;
	}

	@FindBy(xpath = "//textarea[@class='quick-add' and@placeholder='Add a Habit']")
	private WebElement AddhabitTextField;

	@FindBy(xpath = "//textarea[@class='quick-add' and@placeholder='Add a Daily']")
	private WebElement AddDailTextField;

	@FindBy(xpath = "//textarea[@placeholder='Add a To Do']")
	private WebElement AddToDoTextField;

	public WebElement getAddToDoTextField() {
		return AddToDoTextField;
	}

	@FindBy(xpath = "//textarea[@class='quick-add'and@placeholder='Add a Reward']")
	private WebElement AddReward;

	@FindBy(xpath = "//div[@class='filter small-text' and contains(text(),'All')]")
	private WebElement AllLink;

	@FindBy(xpath = "//div[@class='filter small-text active' and contains(normalize-space(),'Strong')]")
	private WebElement StrongLink;

	@FindBy(xpath = "//div[@class='filter small-text' and contains(text(),'Not Due')]")
	private WebElement NotDueLink;
	@FindBy(xpath = "//div[@class='filter small-text active' and contains(text(),' Scheduled ')]")
	private WebElement ScheduledLink;
	@FindBy(xpath = "//div[@class='filter small-text' and contains(text(),' Complete ')]")
	private WebElement CompleteLink;
	@FindBy(xpath = "//div[@class='filter small-text' and contains(text(),' Custom ')]")
	private WebElement CustomLink;
	@FindBy(xpath = "//div[@class='filter small-text active' and contains(text(),' Wishlist ')]")
	private WebElement WishlistLink;
	@FindBy(xpath = "(//textarea[@placeholder='Add a Habit']/../descendant::div[@class='svg-icon positive'])[1]")
	private WebElement ScoreUpButton;
	@FindBy(xpath = "(//textarea[@placeholder='Add a Habit']/../descendant::div[@class='svg-icon negative'])[1]")
	private WebElement ScoredownButton;
	@FindBy(xpath = "(//textarea[@placeholder='Add a Daily']/../descendant::div[@class='task-control daily-todo-control task-good-control-inner-daily-todo'])")
	private WebElement DailiesCheckBox;
	@FindBy(xpath = "(//textarea[@placeholder='Add a Daily']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement DailiesOptionKebab;

	@FindBy(xpath = "(//textarea[@placeholder='Add a To Do']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement ToDoOptionKebab;
	@FindBy(xpath = "(//textarea[@placeholder='Add a Habit']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement HabitsOptionKebab;
	@FindBy(xpath = "(//div[@class='d-flex' ]/descendant :: span[@class='text'])[1]")
	private WebElement HabitKebabOptionEdit;
	@FindBy(xpath = "(//div[@class='d-flex' ]/descendant :: span[@class='text'])[2]")
	private WebElement HabitKebabOptionToTop;
	@FindBy(xpath = "(//div[@class='d-flex' ]/descendant :: span[@class='text'])[3]")
	private WebElement HabitKebabOptionToDoBottom;
	@FindBy(xpath = "(//div[@class='d-flex' ]/descendant :: span[@class='text'])[4]")
	private WebElement HabitKebabOptionDelete;
	@FindBy(xpath = "//div[@class='filter small-text' and contains(text(),'Not Due')]")
	private WebElement Shirt;

	public WebElement getShirt() {
		return Shirt;
	}

	@FindBy(xpath = "(//div[@class='task-content']/descendant :: span[@class='text'])[1]")
	private WebElement DailiesKebabOptionEdit;

	@FindBy(xpath = "//div[contains(@class,'modal-content')]//descendant:: button[text()=' Cancel ']")
	private WebElement CancelButton;

	public WebElement getCancelButton() {
		return CancelButton;
	}

	@FindBy(xpath = "(//div[contains(@class,'habitica-menu-dropdown-toggle')] /following-sibling::div[contains(@class,'dropdown-menu')] /descendant::a[normalize-space()='Customize Avatar'])[2]")
	private WebElement CustomizeAvatarLink;
	@FindBy(xpath = "(//div[@class='task-content']/descendant::span[@class='text'])[2]")
	private WebElement DailiesKebabOptionToTop;

	public WebElement getCustomizeAvatarLink() {
		return CustomizeAvatarLink;
	}

	@FindBy(xpath = "//a[text()=' Shops ']")
	private WebElement ShopsLink;

	public WebElement getShopsLink() {
		return ShopsLink;
	}

	@FindBy(xpath = "(//div[@class='task-content']/descendant::span[@class='text'])[3]")
	private WebElement DailiesKebabOptionToBottom;

	public WebElement getYellowShirt() {
		return YellowShirt;
	}

	@FindBy(xpath = "//div[@id='broad_shirt_yellow']")
	private WebElement YellowShirt;

	public WebElement getBlueShirt() {
		return BlueShirt;
	}

	@FindBy(xpath = "//div[@id='broad_shirt_blue']")
	private WebElement BlueShirt;
	@FindBy(xpath = "(//div[@class='task-content']/descendant:: span[@class='text'])[4]")
	private WebElement DailiesKebabOptionDelete;
	@FindBy(xpath = "//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[1]")
	private WebElement TodoKebabOptionEdit;

	@FindBy(xpath = "//a[text()='  Party ']")
	private WebElement PartyLink;

	public WebElement getPartyLink() {
		return PartyLink;
	}

	@FindBy(xpath = "//a[text()=' Group ']")
	private WebElement GroupLink;

	public WebElement getGroupLink() {
		return GroupLink;
	}

	public WebElement getHelpLink1() {
		return HelpLink;
	}

	public WebElement getChallengesLink() {
		return ChallengesLink;
	}

	@FindBy(xpath = "//a[text()=' Help ' ]")
	private WebElement HelpLink;
	@FindBy(xpath = "//a[text()=' Challenges ' ]")
	private WebElement ChallengesLink;
	@FindBy(xpath = "//a[text()=' Tasks ']")
	private WebElement TasksLink;

	public WebElement getTasksLink() {
		return TasksLink;
	}

	@FindBy(xpath = "//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[4]")
	private WebElement ToDoKebabOptionToTop;
	@FindBy(xpath = "//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[7]")
	private WebElement ToDoKebabOptionToBottom;
	@FindBy(xpath = "//div[@class='member-stats']/descendant::span[5]")
	private WebElement DisplayName;
	@FindBy(xpath = "//a[text()=' Inventory ']")
	private WebElement Inventorylink;
	@FindBy(xpath = "//div[@class='member-stats']/descendant :: span[5]")
	private WebElement Health;
	@FindBy(xpath = "//div[@class='member-stats']/descendant :: span[6]")
	private WebElement Experience;
	@FindBy(xpath = "//div[@class='member-stats']/descendant :: span[7]")
	private WebElement Mana;

	public WebElement getInventoryLink() {
		return Inventorylink;
	}

	@FindBy(xpath = "//div[@class='item-with-icon gem']/span")
	private WebElement Gems;
	@FindBy(xpath = "//div[@class='form-inline desktop-only']/descendant ::div[@class='top-menu-icon svg-icon']")
	private WebElement Notification;

	public WebElement getNotification() {
		return Notification;
	}

	@FindBy(xpath = "//div[@class='item-with-icon gold']/span")
	private WebElement Gold;
	@FindBy(xpath = "(//button[text()=' Learn More '])[2]")
	private WebElement LearnMoreButton;

	public WebElement getLearnMoreButton() {
		return LearnMoreButton;
	}

	@FindBy(xpath = "(//div[@class='top-menu-icon svg-icon mr-2'])[3]")
	private WebElement UserIcon;
	@FindBy(xpath = "//button[@class='btn btn-secondary dropdown-toggle ml-2 d-flex align-items-center search-button']")
	private WebElement TagsDropdown;

	public WebElement getTagsDropdown() {
		return TagsDropdown;
	}

	@FindBy(xpath = "(//a[.='Log Out'])[2]")
	private WebElement LogoutLink;
	@FindBy(xpath = "(//a[.='Profile'])[2]")
	private WebElement profileLink;

	public WebElement getAddTaskButton() {
		return AddTaskButton;
	}

	@FindBy(xpath = "//textarea[@placeholder='Add a Habit']")
	private WebElement AddHabitTextField;

	public WebElement getAddHabitTextField() {
		return AddHabitTextField;
	}

	public WebElement getAddDailTextField() {
		return AddDailTextField;
	}

	public WebElement getAddReward() {
		return AddReward;
	}

	public WebElement getAllLink() {
		return AllLink;
	}

	public WebElement getStrongLink() {
		return StrongLink;
	}

	public WebElement getNotDueLink() {
		return NotDueLink;
	}

	public WebElement getScheduledLink() {
		return ScheduledLink;
	}

	public WebElement getCompleteLink() {
		return CompleteLink;
	}

	public WebElement getCustomLink() {
		return CustomLink;
	}

	public WebElement getWishlistLink() {
		return WishlistLink;
	}

	public WebElement getScoreUpButton() {
		return ScoreUpButton;
	}

	public WebElement getScoredownButton() {
		return ScoredownButton;
	}

	@FindBy(xpath = "(//div[contains(@class,'type_daily')]//div[contains(@class,'task-control')])[1]")
	private WebElement DailiesChekBox;

	public WebElement getDailiesChekBox() {
		return DailiesChekBox;
	}

	public WebElement getDailiesOptionKebab() {
		return DailiesOptionKebab;
	}

	public WebElement getToDoOptionKebab() {
		return ToDoOptionKebab;
	}

	public WebElement getHabitsOptionKebab() {
		return HabitsOptionKebab;
	}

	public WebElement getHabitKebabOptionToTop() {
		return HabitKebabOptionToTop;
	}

	public WebElement getHabitKebabOptionEdit() {
		return HabitKebabOptionEdit;
	}

	@FindBy(xpath = "(//div[contains(@class,'dropdown-item')]//span[normalize-space()='To bottom']/ancestor::div[contains(@class,'dropdown-item')])[1]")
	private WebElement HabitKebabOptionToBottom;

	public WebElement getHabitKebabOptionToBottom() {
		return HabitKebabOptionToBottom;
	}

	private WebElement DailiesKebabOptionToEdit;

	public WebElement getDailiesKebabOptionToEdit() {
		return DailiesKebabOptionToEdit;
	}

	public WebElement getHabitKebabOptionDelete() {
		return HabitKebabOptionDelete;
	}

	public WebElement getDailiesKebabOptionToTop() {
		return DailiesKebabOptionToTop;
	}

	public WebElement getDailiesKebabOptionToBottom() {
		return DailiesKebabOptionToBottom;
	}

	public WebElement getDailiesKebabOptionDelete() {
		return DailiesKebabOptionDelete;
	}

	@FindBy(xpath = "(//div[@class='dropdown-item edit-task-item']//span[text()='Edit']/ancestor::span[@class='dropdown-icon-item'])[91]")
	private WebElement ToDoKebabOptionEdit;

	public WebElement getToDoKebabOptionEdit() {
		return ToDoKebabOptionEdit;
	}

	public WebElement getToDoKebabOptionToTop() {
		return ToDoKebabOptionToTop;
	}

	public WebElement getToDoKebabOptionToBottom() {
		return ToDoKebabOptionToBottom;
	}

	public WebElement getDisplayName() {
		return DisplayName;
	}

	public WebElement getHealth() {
		return Health;
	}

	public WebElement getExperience() {
		return Experience;
	}

	public WebElement getMana() {
		return Mana;
	}

	public WebElement getGems() {
		return Gems;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	public WebElement getHelpLink() {
		return HelpLink;
	}

	public WebElement getGold() {

		return Gold;
	}

	public WebElement getLogoutLink() {

		return LogoutLink;
	}

	public WebElement getProfileLink() {

		return profileLink;
	}

	public WebElement getSettingLink() {
		return SettingLink;
	}

	@FindBy(xpath = "(//a[text()=' Settings '])[2]")
	private WebElement SettingLink;

	public WebElement getUserIcon() {
		return UserIcon;
	}

	@FindBy(xpath = "//button[text()=' Save ']")
	private WebElement SaveButton;

	public WebElement getSaveButton() {
		return SaveButton;
	}

}
