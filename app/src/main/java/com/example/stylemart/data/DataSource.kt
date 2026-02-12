package com.example.stylemart.data

import com.example.stylemart.model.Product

object DataSource {

    val categories = listOf("All", "Tops", "Dresses", "Shoes", "Bags", "Accessories")

    val products = listOf(
        Product(1, "Floral Summer Dress", "Zara", 899, 2499, "M", "Dresses",
            "Like New", "priya_styles", 4.8f,
            "Beautiful floral dress, worn only once. Perfect for summer outings. No stains or damage.",
            0xFFFFCDD2),
        Product(2, "Classic White Sneakers", "Nike", 1499, 4995, "UK 7", "Shoes",
            "Good", "sneakerhead_99", 4.5f,
            "Nike Air Force 1, used for 3 months. Minor creasing on toe box. Soles still in great condition.",
            0xFFC8E6C9),
        Product(3, "Leather Tote Bag", "H&M", 599, 1499, "One Size", "Bags",
            "Like New", "fashionista_23", 4.9f,
            "Spacious leather tote, barely used. Fits a laptop and all daily essentials.",
            0xFFFFE0B2),
        Product(4, "Striped Cotton Top", "Mango", 349, 999, "S", "Tops",
            "New with Tags", "trendy_closet", 4.7f,
            "Brand new with tags! Never worn. Bought but doesn't fit. Perfect for casual outings.",
            0xFFBBDEFB),
        Product(5, "Gold Hoop Earrings", "Accessorize", 199, 599, "One Size", "Accessories",
            "Like New", "jewel_box", 4.6f,
            "Lightweight gold-toned hoops. Hypoallergenic. Comes with original pouch.",
            0xFFE1BEE7),
        Product(6, "Denim Jacket", "Levi's", 1299, 3499, "L", "Tops",
            "Good", "vintage_vault", 4.4f,
            "Classic Levi's denim jacket. Some fading which adds to the vintage look. No tears or damage.",
            0xFFBBDEFB),
        Product(7, "Block Heel Sandals", "Steve Madden", 799, 2200, "UK 6", "Shoes",
            "Like New", "heel_heaven", 4.8f,
            "Barely worn block heels. Comfortable for all-day wear. Neutral nude color.",
            0xFFC8E6C9),
        Product(8, "Mini Crossbody Bag", "Charles & Keith", 699, 1800, "One Size", "Bags",
            "New with Tags", "bag_boutique", 5.0f,
            "Brand new crossbody with tags. Perfect for evenings out. Adjustable strap.",
            0xFFFFE0B2),
        Product(9, "Floral Maxi Dress", "AND", 749, 1999, "XS", "Dresses",
            "Good", "boho_babe", 4.3f,
            "Flowy maxi dress, perfect for beach or casual wear. Minor thread pull on the hem.",
            0xFFFFCDD2),
        Product(10, "Pearl Necklace", "Fossil", 449, 1299, "One Size", "Accessories",
            "Like New", "luxe_finds", 4.9f,
            "Delicate pearl necklace, worn twice. Comes in original box. Perfect gift.",
            0xFFE1BEE7),
        Product(11, "Wrap Midi Dress", "Forever 21", 599, 1599, "M", "Dresses",
            "Like New", "style_queen", 4.6f,
            "Elegant wrap dress in deep burgundy. Worn twice for office events. Dry cleaned.",
            0xFFFFCDD2),
        Product(12, "Canvas Backpack", "Wildcraft", 899, 2499, "One Size", "Bags",
            "Good", "travel_tales", 4.2f,
            "Sturdy canvas backpack, perfect for college. Multiple compartments. Minor wear on straps.",
            0xFFFFE0B2)
    )
}
