package guru.qa;

import guru.qa.data.Product;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class IkeaTests {

    @BeforeEach
    void setUp() {
        open("https://www.ikea.com/ee/en/");
    }


    @ValueSource(strings = {
            "table", "plate", "lamp"
    })
    @ParameterizedTest(name = "Search for {0} should return non-empty results.")
    void searchProductsTest(String searchQuery) {
        $("#ikea-search-input").setValue(searchQuery).pressEnter();
        webdriver().shouldHave(urlContaining(searchQuery));
        $$("[data-testid='plp-product-card']")
                .shouldBe(sizeGreaterThan(0));
    }

    @CsvSource(value = {
            "table, Table",
            "plate, Plate",
            "lamp, Lamp"
    })
    @ParameterizedTest(name = "Search for {0} should return {1}} results.")
    void searchForCategoryTest(String searchQuery, String expectedText) {
        $("#ikea-search-input").setValue(searchQuery).pressEnter();

        $(".plp-price-module__description").shouldHave(text(expectedText));
    }

    @EnumSource(Product.class)
    @ParameterizedTest (name = "Search for {0}")
    void searchProductEnumTest(Product product) {
        $("#ikea-search-input").setValue(product.getQuery()).pressEnter();
        webdriver().shouldHave(urlContaining(product.getQuery()));
        $$("[data-testid='plp-product-card']")
                .shouldBe(sizeGreaterThan(0));
    }

    @AfterAll
    static void tearDown() {
        closeWebDriver();
    }


}
