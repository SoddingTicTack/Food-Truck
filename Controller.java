package app;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
public class Controller {

    private int leftCheeseStock = 0;
    private int rightCheeseStock = 0;
    private int leftFantaStock = 0;
    private int rightFantaStock = 0;
    private int leftSpriteStock = 0;
    private int rightSpriteStock = 0;
    private int rootBeerStock = 0;
    private int waterStock = 0;
    private double totalCost = 0.0;
    private double revenue = 0.0;

    private int cheeseSold = 0;
    private int fantaSold = 0;
    private int spriteSold = 0;
    private int rootbeerSold = 0;
    private int waterSold = 0;

    @FXML 
    private Label leftCheeseLabel;
    @FXML 
    private Label rightCheeseLabel;
    @FXML 
    private Label leftFantaLabel;
    @FXML 
    private Label rightFantaLabel;
    @FXML 
    private Label leftSpriteLabel;
    @FXML 
    private Label rightSpriteLabel;
    @FXML 
    private Label rootBeerLabel;
    @FXML 
    private Label waterLabel;
    @FXML
    private Label finalLabel;
    @FXML
    private Label cheeseNum;
    @FXML
    private Label fantaNum;
    @FXML
    private Label spriteNum;
    @FXML
    private Label rootbeerNum;
    @FXML
    private Label waterNum;
    @FXML
    private Label revLabel;

    @FXML 
    private Button leftCheeseButton;
    @FXML 
    private Button leftFantaButton;
    @FXML 
    private Button leftSpriteButton;
    @FXML 
    private Button rootBeerButton;
    @FXML 
    private Button waterButton;
    @FXML
    private Button finalButton;



    @FXML
    private void initialize() {
        leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
        rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
        leftFantaLabel.setText("Fanta: " + leftFantaStock);
        rightFantaLabel.setText("Fanta: " + rightFantaStock);
        leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
        rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
        rootBeerLabel.setText("Root Beer: " + rootBeerStock);
        waterLabel.setText("Water: " + waterStock);
        finalLabel.setText("Total Cost: $" + totalCost + "0");
        revLabel.setText("Total Revenue: $" + revenue + "0");
        cheeseNum.setText("# of Grilled Cheese Sold: " + cheeseSold);
        fantaNum.setText("# of Fanta Sold: " + fantaSold);
        spriteNum.setText("# of Sprite Sold: " + spriteSold);
        rootbeerNum.setText("# of Root Beer Sold: " + rootbeerSold);
        waterNum.setText("# of Water Sold: " + waterSold);
        leftCheeseButton.setDisable(true);
        leftFantaButton.setDisable(true);
        leftSpriteButton.setDisable(true);
        rootBeerButton.setDisable(true);
        waterButton.setDisable(true);
        finalButton.setDisable(true);
    }

    @FXML
    private void buyGrilledCheese() {
        if (leftCheeseStock == 0 && rightCheeseStock == 0) {
            leftCheeseButton.setDisable(true);
        } else if (leftCheeseStock > rightCheeseStock) {
            --leftCheeseStock;
            ++cheeseSold;
            totalCost += 2;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
            rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
            finalButton.setDisable(false);
            if (leftCheeseStock == 0 && rightCheeseStock == 0) {
                leftCheeseButton.setDisable(true);
            }
        } else if (rightCheeseStock >= leftCheeseStock) {
            --rightCheeseStock;
            ++cheeseSold;
            totalCost += 2;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
            rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
            finalButton.setDisable(false);
            if (leftCheeseStock == 0 && rightCheeseStock == 0) {
                leftCheeseButton.setDisable(true);
            }
        }
    }

    @FXML
    private void buyFanta() {
        if (leftFantaStock == 0 && rightFantaStock == 0) {
            leftFantaButton.setDisable(true);
        } else if (leftFantaStock > rightFantaStock) {
            --leftFantaStock;
            ++fantaSold;
            totalCost += 1;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftFantaLabel.setText("Fanta: " + leftFantaStock);
            rightFantaLabel.setText("Fanta: " + rightFantaStock);
            finalButton.setDisable(false);
            if (leftFantaStock == 0 && rightFantaStock == 0) {
                leftFantaButton.setDisable(true);
            }
        } else if (rightFantaStock >= leftFantaStock) {
            --rightFantaStock;
            ++fantaSold;
            totalCost += 1;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftFantaLabel.setText("Fanta: " + leftFantaStock);
            rightFantaLabel.setText("Fanta: " + rightFantaStock);
            finalButton.setDisable(false);
            if (leftFantaStock == 0 && rightFantaStock == 0) {
                leftFantaButton.setDisable(true);
            }
        }
    }

    @FXML
    private void buySprite() {
        if (leftSpriteStock == 0 && rightSpriteStock == 0) {
            leftSpriteButton.setDisable(true);
        } else if (leftSpriteStock > rightSpriteStock) {
            --leftSpriteStock;
            ++spriteSold;
            totalCost += 1;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
            rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
            finalButton.setDisable(false);
            if (leftSpriteStock == 0 && rightSpriteStock == 0) {
                leftSpriteButton.setDisable(true);
            }
        } else if (rightSpriteStock >= leftSpriteStock) {
            --rightSpriteStock;
            ++spriteSold;
            totalCost += 1;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
            rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
            finalButton.setDisable(false);
            if (leftSpriteStock == 0 && rightSpriteStock == 0) {
                leftSpriteButton.setDisable(true);
            }
        }
    }

    @FXML
    private void buyRootBeer() {
        if (rootBeerStock == 0) {
            rootBeerButton.setDisable(true);
        } else {
            --rootBeerStock;
            ++rootbeerSold;
            totalCost += 1;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            rootBeerLabel.setText("Root Beer: " + rootBeerStock);
            finalButton.setDisable(false);
            if (rootBeerStock == 0) {
                rootBeerButton.setDisable(true);
            }
        }
    }

    @FXML
    private void  buyWater() {
        if (waterStock == 0) {
            waterButton.setDisable(true);
        } else {
            --waterStock;
            ++waterSold;
            totalCost += 0.5;
            finalLabel.setText("Total Cost: $" + totalCost + "0");
            waterLabel.setText("Water: " + waterStock);
            finalButton.setDisable(false);
            if (waterStock == 0) {
                waterButton.setDisable(true);
            }
        }
    }

    @FXML
    private void finalPurchase() {
        revenue += totalCost;
        totalCost = 0.0;
        finalLabel.setText("Total Cost: $" + totalCost + "0");
        cheeseNum.setText("# of Grilled Cheese Sold: " + cheeseSold);
        fantaNum.setText("# of Fanta Sold: " + fantaSold);
        spriteNum.setText("# of Sprite Sold: " + spriteSold);
        rootbeerNum.setText("# of Root Beer Sold: " + rootbeerSold);
        waterNum.setText("# of Water Sold: " + waterSold);
        revLabel.setText("Total Revenue: $" + revenue + "0");
        finalButton.setDisable(true);
    }

    @FXML
    private void stockCheeseL1() {
        leftCheeseStock += 1;
        if (leftCheeseStock > 32) {
            leftCheeseStock = 32;
        }
        leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockCheeseL5() {
        leftCheeseStock += 5;
        if (leftCheeseStock > 32) {
            leftCheeseStock = 32;
        }
        leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockCheeseL10() {
        leftCheeseStock += 10;
        if (leftCheeseStock > 32) {
            leftCheeseStock = 32;
        }
        leftCheeseLabel.setText("Grilled Cheese: " + leftCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockCheeseR1() {
        rightCheeseStock += 1;
        if (rightCheeseStock > 32) {
            rightCheeseStock = 32;
        }
        rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockCheeseR5() {
        rightCheeseStock += 5;
        if (rightCheeseStock > 32) {
            rightCheeseStock = 32;
        }
        rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockCheeseR10() {
        rightCheeseStock += 10;
        if (rightCheeseStock > 32) {
            rightCheeseStock = 32;
        }
        rightCheeseLabel.setText("Grilled Cheese: " + rightCheeseStock);
        leftCheeseButton.setDisable(false);
    }

    @FXML
    private void stockFantaL1() {
        leftFantaStock += 1;
        if (leftFantaStock > 16) {
            leftFantaStock = 16;
        }
        leftFantaLabel.setText("Fanta: " + leftFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockFantaL5() {
        leftFantaStock += 5;
        if (leftFantaStock > 16) {
            leftFantaStock = 16;
        }
        leftFantaLabel.setText("Fanta: " + leftFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockFantaL10() {
        leftFantaStock += 10;
        if (leftFantaStock > 16) {
            leftFantaStock = 16;
        }
        leftFantaLabel.setText("Fanta: " + leftFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockFantaR1() {
        rightFantaStock += 1;
        if (rightFantaStock > 16) {
            rightFantaStock = 16;
        }
        rightFantaLabel.setText("Fanta: " + rightFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockFantaR5() {
        rightFantaStock += 5;
        if (rightFantaStock > 16) {
            rightFantaStock = 16;
        }
        rightFantaLabel.setText("Fanta: " + rightFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockFantaR10() {
        rightFantaStock += 10;
        if (rightFantaStock > 16) {
            rightFantaStock = 16;
        }
        rightFantaLabel.setText("Fanta: " + rightFantaStock);
        leftFantaButton.setDisable(false);
    }

    @FXML
    private void stockSpriteL1() {
        leftSpriteStock += 1;
        if (leftSpriteStock > 16) {
            leftSpriteStock = 16;
        }
        leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockSpriteL5() {
        leftSpriteStock += 5;
        if (leftSpriteStock > 16) {
            leftSpriteStock = 16;
        }
        leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockSpriteL10() {
        leftSpriteStock += 10;
        if (leftSpriteStock > 16) {
            leftSpriteStock = 16;
        }
        leftSpriteLabel.setText("Sprite: " + leftSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockSpriteR1() {
        rightSpriteStock += 1;
        if (rightSpriteStock > 16) {
            rightSpriteStock = 16;
        }
        rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockSpriteR5() {
        rightSpriteStock += 5;
        if (rightSpriteStock > 16) {
            rightSpriteStock = 16;
        }
        rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockSpriteR10() {
        rightSpriteStock += 10;
        if (rightSpriteStock > 16) {
            rightSpriteStock = 16;
        }
        rightSpriteLabel.setText("Sprite: " + rightSpriteStock);
        leftSpriteButton.setDisable(false);
    }

    @FXML
    private void stockRootBeer1() {
        rootBeerStock += 1;
        if (rootBeerStock > 16) {
            rootBeerStock = 16;
        }
        rootBeerLabel.setText("Root Beer: " + rootBeerStock);
        rootBeerButton.setDisable(false);
    }

    @FXML
    private void stockRootBeer5() {
        rootBeerStock += 5;
        if (rootBeerStock > 16) {
            rootBeerStock = 16;
        }
        rootBeerLabel.setText("Root Beer: " + rootBeerStock);
        rootBeerButton.setDisable(false);
    }

    @FXML
    private void stockRootBeer10() {
        rootBeerStock += 10;
        if (rootBeerStock > 16) {
            rootBeerStock = 16;
        }
        rootBeerLabel.setText("Root Beer: " + rootBeerStock);
        rootBeerButton.setDisable(false);
    }

    @FXML
    private void stockWater1() {
        waterStock += 1;
        if (waterStock > 16) {
            waterStock = 16;
        }
        waterLabel.setText("Water: " + waterStock);
        waterButton.setDisable(false);
    }

    @FXML
    private void stockWater5() {
        waterStock += 5;
        if (waterStock > 16) {
            waterStock = 16;
        }
        waterLabel.setText("Water: " + waterStock);
        waterButton.setDisable(false);
    }

    @FXML
    private void stockWater10() {
        waterStock += 10;
        if (waterStock > 16) {
            waterStock = 16;
        }
        waterLabel.setText("Water: " + waterStock);
        waterButton.setDisable(false);
    }
}