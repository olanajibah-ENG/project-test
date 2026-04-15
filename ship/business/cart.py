from core.product import Product
from .category import Category

class ShoppingCart:
    def __init__(self):
        self.items = []
        self.total_price = 0.0

    # علاقة استخدام: السلة تعتمد على كائن المنتج للحساب
    def add_to_cart(self, product: Product, quantity: int):
        self.items.append({"item": product, "qty": quantity})
        self.total_price += product.price * quantity
