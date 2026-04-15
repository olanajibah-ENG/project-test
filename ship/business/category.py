from core.product import Product
from typing import List

class Category:
    def __init__(self, title: str):
        self.title = title
        # علاقة تجميع: التصنيف يحتوي على عدة منتجات
        self.products: List[Product] = []

    def add_product(self, product: Product):
        self.products.append(product)
