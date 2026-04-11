package com.auraindia.app.data;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.DestinationModel;
import com.auraindia.app.data.catalog.GalleryItemModel;
import com.auraindia.app.data.catalog.ProductModel;
import com.auraindia.app.data.catalog.TourismSectionModel;
import com.auraindia.app.data.catalog.TourismTypeKeys;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * In-app catalog (seed data). Photos load from Unsplash CDN; drawables are offline fallbacks.
 */
public final class CatalogRepository {

    private static final List<DestinationModel> DESTINATIONS = new ArrayList<>();
    private static final List<ProductModel> PRODUCTS = new ArrayList<>();

    static {
        DESTINATIONS.add(new DestinationModel(
                "varanasi",
                "Varanasi",
                TourismTypeKeys.SPIRITUAL,
                "Ancient ghats along the Ganges have drawn pilgrims for centuries—sunrise boats, evening lamps, and narrow lanes of shrines and silk shops.\n\n"
                        + "Dashashwamedh Ganga aarti fills the riverfront with fire and chant; nearby Sarnath recalls the Buddha's first teaching amid peaceful stupas.\n\n"
                        + "Try kachori, jalebi, and Banarasi paan; dress modestly for temples and leave time to wander—the city rewards slow, respectful exploration.",
                "Dev Deepawali, Ganga Mahotsav, Buddha Purnima",
                "https://images.unsplash.com/photo-1561361058-90249012043f?w=900&q=80",
                R.drawable.place_varanasi_art));
        DESTINATIONS.add(new DestinationModel(
                "rishikesh",
                "Rishikesh",
                TourismTypeKeys.SPIRITUAL,
                "Rishikesh sits where the Ganges leaves the Himalayas—ashrams, yoga schools, and swaying bridges above a green river draw seekers and rafters alike.\n\n"
                        + "Mornings bring meditation and gentle classes; afternoons can mean white-water runs or hikes into quieter valleys with pine and prayer flags.\n\n"
                        + "Pack layers for cool evenings, respect rules at cremation ghats, and enjoy sattvic meals and riverside chai between adventures.",
                "International Yoga Festival, Mahashivratri",
                "https://images.unsplash.com/photo-1526216785914-28594c5b6a1a?w=900&q=80",
                R.drawable.place_rishikesh_art));
        DESTINATIONS.add(new DestinationModel(
                "tamil_nadu",
                "Tamil Nadu",
                TourismTypeKeys.HERITAGE,
                "Towering gopurams, Bharatanatyam, and cuisine from mild coconut curries to fiery Chettinad spice define this southern state.\n\n"
                        + "Pongal, chariot festivals, and Chennai's classical season fill the calendar; Kanchipuram silk and Chola bronzes keep craft traditions alive.\n\n"
                        + "Trains and buses link most sights—carry cotton clothes, try filter coffee and dosas, and allow a slow temple circuit for carved detail.",
                "Pongal, Natyanjali, Jallikattu (regional)",
                "https://images.unsplash.com/photo-1582510003544-4d00b7fdf743?w=900&q=80",
                R.drawable.place_tamilnadu_art));
        DESTINATIONS.add(new DestinationModel(
                "jaipur",
                "Jaipur",
                TourismTypeKeys.HERITAGE,
                "Jaipur's pink old city wraps palaces, havelis, and bazaars—Amer and Nahargarh forts rise above streets of gems, block prints, and lac bangles.\n\n"
                        + "Heritage walks and light shows animate Amber after dark; the literature festival and Teej add modern energy to royal traditions.\n\n"
                        + "Wear sturdy shoes on cobbles, bargain politely, and pack a light wrap—winter evenings are cool and the sun is strong by day.",
                "Teej, Jaipur Literature Festival, Gangaur",
                "https://images.unsplash.com/photo-1524492412932-b374872b3fbb?w=900&q=80",
                R.drawable.place_jaipur_art));
        DESTINATIONS.add(new DestinationModel(
                "kerala",
                "Kerala",
                TourismTypeKeys.NATURE,
                "Backwaters, coconut groves, and Ayurvedic retreats earn Kerala the nickname God's own country; houseboats glide canals while Munnar's tea hills sit in cool mist.\n\n"
                        + "Onam brings boat races and flower carpets; temple poorams fill the air with percussion—check ethics around elephants before you go.\n\n"
                        + "Monsoon turns everything emerald; dry season suits beaches. Try sadya on banana leaves and travel slowly—this state rewards a relaxed pace.",
                "Onam, Thrissur Pooram, Vishu",
                "https://images.unsplash.com/photo-1602216059366-3e737771eacd?w=900&q=80",
                R.drawable.place_kerala_art));
        DESTINATIONS.add(new DestinationModel(
                "himachal",
                "Himachal Pradesh",
                TourismTypeKeys.NATURE,
                "Snowy passes, apple orchards, Buddhist pockets in Spiti, and hill stations from Shimla to Dharamshala string together dramatic road trips.\n\n"
                        + "Kullu Dussehra and winter carnivals mix folk dance with mountain hospitality; treks range from day hikes to serious high routes.\n\n"
                        + "Weather shifts fast—carry warm layers, check pass status, and favour homestays for home-cooked dals and careful driving on hairpin bends.",
                "Kullu Dussehra, Losar, Winter Carnival",
                "https://images.unsplash.com/photo-1626621341517-bbf3d9990a23?w=900&q=80",
                R.drawable.place_himachal_art));
        DESTINATIONS.add(new DestinationModel(
                "ladakh",
                "Ladakh",
                TourismTypeKeys.ADVENTURE,
                "High desert valleys, turquoise lakes, and whitewashed monasteries sit under thin air where prayer flags flutter above 5,000 m passes.\n\n"
                        + "Hemis and other festivals bring masked dances; night skies are spectacular when clouds clear.\n\n"
                        + "Plan acclimatization days, check permits, carry reusables to respect fragile ecology, and travel mainly in summer unless you love deep winter quiet.",
                "Hemis Festival, Ladakh Festival",
                "https://images.unsplash.com/photo-1596401057633-f7faf9671546?w=900&q=80",
                R.drawable.place_ladakh_art));
        DESTINATIONS.add(new DestinationModel(
                "meghalaya",
                "Meghalaya",
                TourismTypeKeys.ADVENTURE,
                "Living root bridges, waterfall canyons, and record rainfall create a lush northeast unlike anywhere else on the subcontinent.\n\n"
                        + "Khasi and Garo cultures bring distinct crafts and markets; caving and canyoning need local guides on safe routes.\n\n"
                        + "Waterproof everything, expect slow roads, use leech socks in forests, and ask before photographing people in villages.",
                "Nongkrem, Shad Suk Mynsiem",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?w=900&q=80",
                R.drawable.place_meghalaya_art));
        DESTINATIONS.add(new DestinationModel(
                "goa",
                "Goa",
                TourismTypeKeys.BEACH,
                "Portuguese-influenced chapels, Konkan seafood, and beaches from busy north strips to quieter southern coves define this small coastal state.\n\n"
                        + "Carnival and Shigmo add colour; night markets and spice farms balance lazy swim days with culture inland.\n\n"
                        + "Respect swim flags, use sunscreen, secure bags on crowded sands, and try vindaloo, bebinca, and fresh catch thalis between dips.",
                "Carnival, Shigmo, Sao Joao",
                "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?w=900&q=80",
                R.drawable.place_goa_art));
        DESTINATIONS.add(new DestinationModel(
                "andaman",
                "Andaman Islands",
                TourismTypeKeys.BEACH,
                "White sandbars, coral reefs, mangrove kayaks, and the Cellular Jail memorial blend nature with sober history across this island chain.\n\n"
                        + "Havelock and Neil are favourites for snorkelling and slow rides; some indigenous reserves stay closed—follow rules to protect communities.\n\n"
                        + "Book ferries early in peak season, prefer reef-safe sunscreen, rinse gear after salt water, and enjoy limited connectivity as part of the escape.",
                "Island Tourism Festival",
                "https://images.unsplash.com/photo-1516298773060-cab489102e76?w=900&q=80",
                R.drawable.place_andaman_art));

        addProductsForTamilNadu();
        addProductsForGoa();
        addProductsForVaranasi();
        addProductsForJaipur();
        addProductsForKerala();
        addProductsForHimachal();
        addProductsForRishikesh();
        addProductsForLadakh();
        addProductsForMeghalaya();
        addProductsForAndaman();
    }

    private static void product(String id, String destinationId, String title, String category,
                                String details, double price, String imageUrl, int drawableRes) {
        PRODUCTS.add(new ProductModel(id, destinationId, title, category, details, price, imageUrl, drawableRes));
    }

    private static void addProductsForTamilNadu() {
        String d = "tamil_nadu";
        product("tn_pot", d, "Handmade Chettinad Pot", "Handicraft",
                "Terracotta cookware inspired by Tamil artisan markets.", 649,
                "https://images.unsplash.com/photo-1578749716229-57a8f0213a1f?w=800&q=80", R.drawable.product_pottery_art);
        product("tn_silk", d, "Kanchipuram Silk Scarf", "Dress",
                "Heritage weave pattern scarf for temple visits and festive evenings.", 1899,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=800&q=80", R.drawable.product_textile_art);
        product("tn_bronze", d, "Mini Bronze Deepam", "Handicraft",
                "Palm-sized lamp inspired by Chola metalwork traditions.", 1199,
                "https://images.unsplash.com/photo-1608501821307-e163adc653e0?w=800&q=80", R.drawable.product_brass_art);
        product("tn_spice", d, "Chettinad Spice Tin", "Food",
                "Curated whole spices for home-style Tamil cooking.", 449,
                "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=800&q=80", R.drawable.product_tea_art);
        product("tn_basket", d, "Palm-Leaf Basket", "Handicraft",
                "Light market basket woven in coastal village style.", 329,
                "https://images.unsplash.com/photo-1590736969955-71cc94901144?w=800&q=80", R.drawable.product_souvenir_art);
        product("tn_sandal", d, "Kolhapuri-Style Sandals", "Dress",
                "Leather slip-ons for warm days and temple visits.", 899,
                "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=800&q=80", R.drawable.product_shirt_art);
        product("tn_stole", d, "Cotton Temple Stole", "Dress",
                "Breathable wrap for modest dress codes and AC buses.", 549,
                "https://images.unsplash.com/photo-1539533018447-63fcce2678e3?w=800&q=80", R.drawable.product_shawl_art);
        product("tn_journal", d, "Travel Journal (Palm Cover)", "Handicraft",
                "Hand-bound notebook for temple sketches and train notes.", 399,
                "https://images.unsplash.com/photo-1519682337058-a94d519337bc?w=800&q=80", R.drawable.product_souvenir_art);
        product("tn_filter", d, "Brass Filter Coffee Set", "Food",
                "Two-cup drip set for authentic South Indian coffee.", 1299,
                "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=800&q=80", R.drawable.product_pottery_art);
        product("tn_wood", d, "Rosewood Bookmark Set", "Handicraft",
                "Inlaid bookmarks inspired by temple ceiling motifs.", 279,
                "https://images.unsplash.com/photo-1452860606245-08befc0ff44b?w=800&q=80", R.drawable.product_souvenir_art);
    }

    private static void addProductsForGoa() {
        String d = "goa";
        product("goa_shirt", d, "Coastal Linen Shirt", "Dress",
                "Breathable linen blend for beach walks and sundown cafés.", 1299,
                "https://images.unsplash.com/photo-1603252109303-2751441dd157?w=800&q=80", R.drawable.product_shirt_art);
        product("goa_shell", d, "Shell & Cork Decor", "Handicraft",
                "Hand-assembled coastal décor from beach-market aesthetics.", 499,
                "https://images.unsplash.com/photo-1505881502353-a8156d28426d?w=800&q=80", R.drawable.product_shell_art);
        product("goa_hat", d, "Wide-Brim Sun Hat", "Dress",
                "Packable straw hat for midday on the sand.", 699,
                "https://images.unsplash.com/photo-1521369909029-2af995882908?w=800&q=80", R.drawable.product_umbrella_art);
        product("goa_tote", d, "Jute Beach Tote", "Handicraft",
                "Roomy natural-fibre bag for towels and snorkel gear.", 459,
                "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=800&q=80", R.drawable.product_souvenir_art);
        product("goa_spice", d, "Recheado Masala Jar", "Food",
                "Goan spice paste for fish and potato roasts at home.", 349,
                "https://images.unsplash.com/photo-1506368083636-6defb67639a4?w=800&q=80", R.drawable.product_tea_art);
        product("goa_map", d, "Illustrated Coast Map", "Handicraft",
                "Art print of south Goan coves and churches.", 599,
                "https://images.unsplash.com/photo-1526778548025-fa2f882cd1f1?w=800&q=80", R.drawable.product_artprint_art);
        product("goa_sandal", d, "Rubber Flip-Flops", "Dress",
                "Grip soles for slippery pool decks and boat landings.", 299,
                "https://images.unsplash.com/photo-1603487742139-8c57ace4921f?w=800&q=80", R.drawable.product_shirt_art);
        product("goa_bottle", d, "Insulated Water Bottle", "Gear",
                "Keeps drinks cold through scooter rides between beaches.", 799,
                "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=800&q=80", R.drawable.product_oil_art);
        product("goa_balm", d, "After-Sun Aloe Gel", "Wellness",
                "Soothing gel for sun and salt after long swims.", 249,
                "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", R.drawable.product_oil_art);
        product("goa_cd", d, "Konkan Music Mix (USB)", "Handicraft",
                "Curated local artists — plug into rental car stereo.", 499,
                "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=800&q=80", R.drawable.product_souvenir_art);
    }

    private static void addProductsForVaranasi() {
        String d = "varanasi";
        product("vz_diya", d, "Brass Diya Set", "Handicraft",
                "Polished brass lamps for aarti ambience — compact for packing.", 899,
                "https://images.unsplash.com/photo-1608501821307-e163adc653e0?w=800&q=80", R.drawable.product_brass_art);
        product("vz_shawl", d, "Cotton Temple Shawl", "Dress",
                "Soft wrap for dawn ghats and cool river breeze.", 749,
                "https://images.unsplash.com/photo-1539533018447-63fcce2678e3?w=800&q=80", R.drawable.product_shawl_art);
        product("vz_rudrak", d, "Rudraksha Bracelet", "Handicraft",
                "Simple wrist mala from lanes near Vishwanath.", 199,
                "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=800&q=80", R.drawable.product_mala_art);
        product("vz_incense", d, "Temple Incense Bundle", "Wellness",
                "Sandalwood-forward sticks for quiet evenings.", 299,
                "https://images.unsplash.com/photo-1544367567-0f2fcb009e0b?w=800&q=80", R.drawable.product_yoga_art);
        product("vz_silk", d, "Banarasi Pocket Square", "Dress",
                "Small silk accent for festive dinners.", 899,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=800&q=80", R.drawable.product_textile_art);
        product("vz_ganga", d, "Ganges Clay Souvenir Vial", "Handicraft",
                "Sealed keepsake vial — symbolic, not for consumption.", 149,
                "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800&q=80", R.drawable.product_pottery_art);
        product("vz_book", d, "Ghat Photography Zine", "Handicraft",
                "Black-and-white zine by local photographers.", 399,
                "https://images.unsplash.com/photo-1516979187457-637abb4f9353?w=800&q=80", R.drawable.product_artprint_art);
        product("vz_chai", d, "Masala Chai Blend", "Food",
                "Loose tea with cardamom and ginger notes.", 279,
                "https://images.unsplash.com/photo-1564890369478-c89ca6d9cde9?w=800&q=80", R.drawable.product_tea_art);
        product("vz_lotus", d, "Lotus Wood Coasters", "Home",
                "Carved coasters inspired by river offerings.", 449,
                "https://images.unsplash.com/photo-1615876234886-fd9a39fda97f?w=800&q=80", R.drawable.product_souvenir_art);
        product("vz_bag", d, "Cotton Pilgrim Sling Bag", "Dress",
                "Cross-body bag for water, scarf, and small offerings.", 599,
                "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=800&q=80", R.drawable.product_souvenir_art);
    }

    private static void addProductsForJaipur() {
        String d = "jaipur";
        product("jp_bangles", d, "Lac Bangles Set", "Handicraft",
                "Vibrant lac jewellery echoing Johari Bazaar colours.", 599,
                "https://images.unsplash.com/photo-1611591437281-460bfbe1220c?w=800&q=80", R.drawable.product_jewelry_art);
        product("jp_quilt", d, "Jaipuri Cotton Quilt", "Home",
                "Block-print quilt for heritage hotel nights.", 2499,
                "https://images.unsplash.com/photo-1584101930691-83b8c8b17c2b?w=800&q=80", R.drawable.product_quilt_art);
        product("jp_blue", d, "Indigo Dyed Stole", "Dress",
                "Hand-dipped cotton stole from Bagru workshops.", 849,
                "https://images.unsplash.com/photo-1583496661160-fb5886a0aa0b?w=800&q=80", R.drawable.product_textile_art);
        product("jp_puppet", d, "Mini Kathputli Pair", "Handicraft",
                "Rajasthani string puppets for shelf display.", 699,
                "https://images.unsplash.com/photo-1578662996442-48f60103fc96?w=800&q=80", R.drawable.product_artprint_art);
        product("jp_masala", d, "Royal Kitchen Spice Box", "Food",
                "Seven compartments with laal mirch, hing, and more.", 899,
                "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=800&q=80", R.drawable.product_tea_art);
        product("jp_leather", d, "Camel-Leather Journal", "Handicraft",
                "Embossed cover with elephant motif.", 749,
                "https://images.unsplash.com/photo-1544816155-12df9643f363?w=800&q=80", R.drawable.product_souvenir_art);
        product("jp_turban", d, "Cotton Safa Wrap", "Dress",
                "Colourful head wrap for festivals and photos.", 449,
                "https://images.unsplash.com/photo-1520903922819-0fd31126b5e4?w=800&q=80", R.drawable.product_wool_art);
        product("jp_mug", d, "Blue Pottery Mug Pair", "Home",
                "Mughal floral glaze — microwave-safe.", 599,
                "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?w=800&q=80", R.drawable.product_pottery_art);
        product("jp_sun", d, "Desert Sun Cream SPF50", "Wellness",
                "High protection for fort rooftops at noon.", 399,
                "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", R.drawable.product_oil_art);
        product("jp_key", d, "Hawa Mahal Keychain", "Handicraft",
                "Metal cut-out souvenir for your keys.", 149,
                "https://images.unsplash.com/photo-1524492412932-b374872b3fbb?w=800&q=80", R.drawable.product_jewelry_art);
    }

    private static void addProductsForKerala() {
        String d = "kerala";
        product("kl_oil", d, "Coconut Oil Trio", "Wellness",
                "Cold-pressed oils for post-ayurveda care.", 699,
                "https://images.unsplash.com/photo-1608571423902-eed4a5a81015?w=800&q=80", R.drawable.product_oil_art);
        product("kl_tea", d, "Munnar Tea Chest", "Food",
                "Single-origin loose leaf from the Western Ghats.", 899,
                "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=800&q=80", R.drawable.product_tea_art);
        product("kl_sari", d, "Kasavu Cotton Scarf", "Dress",
                "Gold-border accent scarf — festive yet light.", 1299,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=800&q=80", R.drawable.product_textile_art);
        product("kl_net", d, "Mosquito Net Hammock", "Gear",
                "Compact hammock for homestay porches.", 1599,
                "https://images.unsplash.com/photo-1504280390367-361c6d9f38f4?w=800&q=80", R.drawable.product_sarong_art);
        product("kl_spice", d, "Backwater Spice Boat Set", "Food",
                "Cardamom, pepper, and cinnamon in banana-leaf wrap.", 529,
                "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=800&q=80", R.drawable.product_tea_art);
        product("kl_soap", d, "Herbal Ayurvedic Soap Pack", "Wellness",
                "Neem and turmeric bars for humid days.", 349,
                "https://images.unsplash.com/photo-1600857544200-b8b4d7a8b8b8?w=800&q=80", R.drawable.product_oil_art);
        product("kl_cap", d, "Coir Sun Visor", "Dress",
                "Natural fibre visor for canoe afternoons.", 379,
                "https://images.unsplash.com/photo-1521369909029-2af995882908?w=800&q=80", R.drawable.product_umbrella_art);
        product("kl_book", d, "Theyyam Photo Book", "Handicraft",
                "Colour plates of northern Kerala ritual arts.", 1199,
                "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=800&q=80", R.drawable.product_artprint_art);
        product("kl_float", d, "Dry Bag 10L", "Gear",
                "Roll-top bag for houseboat splashes.", 649,
                "https://images.unsplash.com/photo-1559827260-dc66d52bef19?w=800&q=80", R.drawable.product_snorkel_art);
        product("kl_bowl", d, "Coconut Shell Bowl Duo", "Home",
                "Polished shells for snacks or desk bits.", 429,
                "https://images.unsplash.com/photo-1578749716229-57a8f0213a1f?w=800&q=80", R.drawable.product_shell_art);
    }

    private static void addProductsForHimachal() {
        String d = "himachal";
        product("hp_shawl", d, "Kullu Wool Shawl", "Dress",
                "Handwoven accents for mountain evenings.", 1599,
                "https://images.unsplash.com/photo-1520903922819-0fd31126b5e4?w=800&q=80", R.drawable.product_wool_art);
        product("hp_honey", d, "Himalayan Honey Jar", "Food",
                "Forest honey with floral notes from hill markets.", 449,
                "https://images.unsplash.com/photo-1587049352846-4a222e3d9184?w=800&q=80", R.drawable.product_honey_art);
        product("hp_sock", d, "Merino Trek Socks (2-pack)", "Dress",
                "Cushioned socks for long ridge walks.", 499,
                "https://images.unsplash.com/photo-1586350977773-b3b7abc9c19c?w=800&q=80", R.drawable.product_wool_art);
        product("hp_glove", d, "Touchscreen Knit Gloves", "Dress",
                "Scroll maps without freezing fingers.", 399,
                "https://images.unsplash.com/photo-1515347619252-60a937bfabb4?w=800&q=80", R.drawable.product_jacket_art);
        product("hp_tea", d, "Kangra Green Tea Tin", "Food",
                "Floral high-grown leaves from the Dhauladhar slopes.", 579,
                "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=800&q=80", R.drawable.product_tea_art);
        product("hp_pin", d, "Deodar Wood Carving", "Handicraft",
                "Mini temple panel for desk display.", 899,
                "https://images.unsplash.com/photo-1452860606245-08befc0ff44b?w=800&q=80", R.drawable.product_souvenir_art);
        product("hp_bal", d, "Lip Balm SPF", "Wellness",
                "Wind and UV protection for pass crossings.", 199,
                "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=800&q=80", R.drawable.product_oil_art);
        product("hp_flask", d, "Insulated Flask 500ml", "Gear",
                "Keeps chai hot on cold mornings.", 899,
                "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=800&q=80", R.drawable.product_oil_art);
        product("hp_map", d, "Trekking Trail Map Set", "Handicraft",
                "Waterproof sheets for popular day hikes.", 349,
                "https://images.unsplash.com/photo-1526778548025-fa2f882cd1f1?w=800&q=80", R.drawable.product_artprint_art);
        product("hp_apple", d, "Dried Apple Rings", "Food",
                "Chewy orchard snack from Kinnaur.", 279,
                "https://images.unsplash.com/photo-1568702846914-96b305d2aaeb?w=800&q=80", R.drawable.product_honey_art);
    }

    private static void addProductsForRishikesh() {
        String d = "rishikesh";
        product("rk_mat", d, "Travel Yoga Mat", "Wellness",
                "Foldable mat with riverbank grip.", 1299,
                "https://images.unsplash.com/photo-1544367567-0f2fcb009e0b?w=800&q=80", R.drawable.product_yoga_art);
        product("rk_mala", d, "Rudraksha Mala", "Handicraft",
                "Traditional prayer beads from the yoga capital.", 399,
                "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=800&q=80", R.drawable.product_mala_art);
        product("rk_block", d, "Cork Yoga Block Pair", "Wellness",
                "Light blocks for riverside practice.", 799,
                "https://images.unsplash.com/photo-1599901860904-17e6ed7083a0?w=800&q=80", R.drawable.product_yoga_art);
        product("rk_strap", d, "Cotton Stretch Strap", "Wellness",
                "Deepen stretches after long bus rides.", 349,
                "https://images.unsplash.com/photo-1518611012118-696072aa579a?w=800&q=80", R.drawable.product_yoga_art);
        product("rk_journal", d, "Ganga Journal", "Handicraft",
                "Lined pages with mantra cover art.", 459,
                "https://images.unsplash.com/photo-1519682337058-a94d519337bc?w=800&q=80", R.drawable.product_souvenir_art);
        product("rk_incense", d, "Forest Nag Champa", "Wellness",
                "Calming incense for room or balcony.", 249,
                "https://images.unsplash.com/photo-1608571423902-eed4a5a81015?w=800&q=80", R.drawable.product_oil_art);
        product("rk_bottle", d, "Copper Water Bottle", "Gear",
                "Ayurvedic favourite — polish gently.", 999,
                "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=800&q=80", R.drawable.product_brass_art);
        product("rk_short", d, "Quick-Dry River Shorts", "Dress",
                "Light shorts for rafting and dips.", 899,
                "https://images.unsplash.com/photo-1591195853828-11db59a44f6b?w=800&q=80", R.drawable.product_shirt_art);
        product("rk_tee", d, "Organic Cotton Om Tee", "Dress",
                "Soft tee for cafés and classes.", 649,
                "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=800&q=80", R.drawable.product_shirt_art);
        product("rk_balm", d, "Muscle Balm Tin", "Wellness",
                "Herbal rub after long treks.", 299,
                "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", R.drawable.product_oil_art);
    }

    private static void addProductsForLadakh() {
        String d = "ladakh";
        product("ld_jacket", d, "Fleece Travel Jacket", "Dress",
                "Layer for wind and sudden temperature drops.", 2199,
                "https://images.unsplash.com/photo-1551488831-00ddcb6c6bd3?w=800&q=80", R.drawable.product_jacket_art);
        product("ld_thangka", d, "Mini Thangka Print", "Handicraft",
                "Art print inspired by monastery palettes.", 1299,
                "https://images.unsplash.com/photo-1578662996442-48f60103fc96?w=800&q=80", R.drawable.product_artprint_art);
        product("ld_buff", d, "Windproof Neck Gaiter", "Dress",
                "Dust and cold shield on bike rides.", 449,
                "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=800&q=80", R.drawable.product_wool_art);
        product("ld_sun", d, "High-Altitude Sunscreen", "Wellness",
                "SPF50+ for thin UV at passes.", 599,
                "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", R.drawable.product_oil_art);
        product("ld_glove", d, "Fleece Liner Gloves", "Dress",
                "Under-shell warmth for Pangong breezes.", 399,
                "https://images.unsplash.com/photo-1515347619252-60a937bfabb4?w=800&q=80", R.drawable.product_jacket_art);
        product("ld_flag", d, "Prayer Flag Garland", "Handicraft",
                "Compact set for ethical home display.", 699,
                "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800&q=80", R.drawable.product_mala_art);
        product("ld_tea", d, "Butter Tea Mix", "Food",
                "Instant savoury tea sachets — add hot water.", 349,
                "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=800&q=80", R.drawable.product_tea_art);
        product("ld_stick", d, "Trekking Poles Pair", "Gear",
                "Aluminium poles for river crossings.", 2199,
                "https://images.unsplash.com/photo-1478131143081-80f7f84ca84d?w=800&q=80", R.drawable.product_snorkel_art);
        product("ld_patch", d, "Khardung La Patch", "Handicraft",
                "Sew-on souvenir for jackets or bags.", 149,
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=800&q=80", R.drawable.product_jacket_art);
        product("ld_ox", d, "Portable Oxygen Can (demo)", "Wellness",
                "Illustrative travel-size can — consult doctors.", 899,
                "https://images.unsplash.com/photo-1576091160399-112ba8d25d1d?w=800&q=80", R.drawable.product_oil_art);
    }

    private static void addProductsForMeghalaya() {
        String d = "meghalaya";
        product("mg_umbrella", d, "Weaves Umbrella", "Handicraft",
                "Colour-pop umbrella for monsoon markets.", 799,
                "https://images.unsplash.com/photo-1554224154-26032ffc0d07?w=800&q=80", R.drawable.product_umbrella_art);
        product("mg_honey", d, "Forest Honey", "Food",
                "Small-batch hill honey, deep amber.", 529,
                "https://images.unsplash.com/photo-1587049352846-4a222e3d9184?w=800&q=80", R.drawable.product_honey_art);
        product("mg_poncho", d, "Packable Rain Poncho", "Dress",
                "Clear panel hood for misty bridges.", 399,
                "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=800&q=80", R.drawable.product_jacket_art);
        product("mg_boot", d, "Trail Shoe Covers", "Gear",
                "Mud guards for root-bridge hikes.", 459,
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800&q=80", R.drawable.product_snorkel_art);
        product("mg_bamboo", d, "Bamboo Straw Set", "Handicraft",
                "Reusable straws and cleaner brush.", 249,
                "https://images.unsplash.com/photo-1590736969955-71cc94901144?w=800&q=80", R.drawable.product_souvenir_art);
        product("mg_tea", d, "Orange Pekoe Loose Tea", "Food",
                "Bright cup for rainy afternoons.", 329,
                "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=800&q=80", R.drawable.product_tea_art);
        product("mg_scarf", d, "Handwoven Eri Silk Scarf", "Dress",
                "Soft peace silk from village cooperatives.", 1799,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=800&q=80", R.drawable.product_textile_art);
        product("mg_soap", d, "Turmeric & Pine Soap", "Wellness",
                "Forest scent after canyon treks.", 299,
                "https://images.unsplash.com/photo-1600857544200-b8b4d7a8b8b8?w=800&q=80", R.drawable.product_oil_art);
        product("mg_print", d, "Living Bridge Photo Print", "Handicraft",
                "A3 matte print for your wall.", 899,
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?w=800&q=80", R.drawable.product_artprint_art);
        product("mg_bag", d, "Waxed Canvas Dry Sack", "Gear",
                "Keep electronics safe in downpours.", 749,
                "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=800&q=80", R.drawable.product_souvenir_art);
    }

    private static void addProductsForAndaman() {
        String d = "andaman";
        product("an_snorkel", d, "Compact Snorkel Kit", "Gear",
                "Travel set for calm reef bays — rinse after salt.", 1799,
                "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=800&q=80", R.drawable.product_snorkel_art);
        product("an_sarong", d, "Island Cotton Sarong", "Dress",
                "Quick-dry wrap for Havelock and Neil hops.", 899,
                "https://images.unsplash.com/photo-1506629086855-07cb5f6a1dff?w=800&q=80", R.drawable.product_sarong_art);
        product("an_towel", d, "Microfibre Beach Towel", "Gear",
                "Sand shakes off — packs small.", 599,
                "https://images.unsplash.com/photo-1559827260-dc66d52bef19?w=800&q=80", R.drawable.product_sarong_art);
        product("an_mask", d, "Anti-Fog Snorkel Mask", "Gear",
                "Wide lens for reef colours.", 1299,
                "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=800&q=80", R.drawable.product_snorkel_art);
        product("an_float", d, "Inflatable Swim Vest", "Gear",
                "Light confidence for calm lagoons.", 799,
                "https://images.unsplash.com/photo-1530549387789-4c1017266635?w=800&q=80", R.drawable.product_snorkel_art);
        product("an_shell", d, "Polished Cowrie Garland", "Handicraft",
                "Ethically sourced shell décor.", 349,
                "https://images.unsplash.com/photo-1505881502353-a8156d28426d?w=800&q=80", R.drawable.product_shell_art);
        product("an_coral", d, "Reef-Safe Sunscreen Duo", "Wellness",
                "Mineral filters — pair for two travellers.", 899,
                "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", R.drawable.product_oil_art);
        product("an_map", d, "Island Hopping Map", "Handicraft",
                "Ferry routes and dive sites illustrated.", 449,
                "https://images.unsplash.com/photo-1526778548025-fa2f882cd1f1?w=800&q=80", R.drawable.product_artprint_art);
        product("an_hat", d, "Floatable Sun Hat", "Dress",
                "Foam brim — bobs if dropped.", 549,
                "https://images.unsplash.com/photo-1521369909029-2af995882908?w=800&q=80", R.drawable.product_umbrella_art);
        product("an_post", d, "Vintage Cellular Jail Postcards", "Handicraft",
                "Set of 6 archival prints.", 299,
                "https://images.unsplash.com/photo-1516979187457-637abb4f9353?w=800&q=80", R.drawable.product_souvenir_art);
    }

    private CatalogRepository() {
    }

    public static List<DestinationModel> allDestinations() {
        return Collections.unmodifiableList(DESTINATIONS);
    }

    public static List<DestinationModel> popularForHome() {
        List<DestinationModel> list = new ArrayList<>();
        String[] ids = {"tamil_nadu", "goa", "jaipur", "kerala", "varanasi", "ladakh"};
        for (String id : ids) {
            DestinationModel d = getDestinationById(id);
            if (d != null) {
                list.add(d);
            }
        }
        return list;
    }

    public static DestinationModel getDestinationById(String id) {
        for (DestinationModel d : DESTINATIONS) {
            if (d.id.equals(id)) {
                return d;
            }
        }
        return null;
    }

    public static ProductModel getProductById(String productId) {
        for (ProductModel p : PRODUCTS) {
            if (p.id.equals(productId)) {
                return p;
            }
        }
        return null;
    }

    public static List<ProductModel> productsForDestination(String destinationId) {
        List<ProductModel> list = new ArrayList<>();
        for (ProductModel p : PRODUCTS) {
            if (p.destinationId.equals(destinationId)) {
                list.add(p);
            }
        }
        if (list.isEmpty()) {
            DestinationModel dest = getDestinationById(destinationId);
            String name = dest != null ? dest.name : "India";
            list.add(new ProductModel("gen_scarf", destinationId, "Travel Scarf", "Dress",
                    "Versatile wrap for buses, trains, and cool evenings.", 699,
                    "https://images.unsplash.com/photo-1520903922819-0fd31126b5e4?w=800&q=80",
                    R.drawable.product_wool_art));
            list.add(new ProductModel("gen_kit", destinationId, name + " Souvenir Mini-Kit", "Handicraft",
                    "Stamped tote with local teas, postcard, and spice sampler (illustrative).", 999,
                    "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=800&q=80",
                    R.drawable.product_souvenir_art));
        }
        return list;
    }

    public static List<TourismSectionModel> tourismSections() {
        List<TourismSectionModel> sections = new ArrayList<>();
        sections.add(new TourismSectionModel(
                TourismTypeKeys.SPIRITUAL,
                R.string.type_spiritual,
                R.drawable.ic_type_spiritual,
                R.color.type_spiritual,
                filter(TourismTypeKeys.SPIRITUAL)));
        sections.add(new TourismSectionModel(
                TourismTypeKeys.HERITAGE,
                R.string.type_heritage,
                R.drawable.ic_type_heritage,
                R.color.type_heritage,
                filter(TourismTypeKeys.HERITAGE)));
        sections.add(new TourismSectionModel(
                TourismTypeKeys.NATURE,
                R.string.type_nature,
                R.drawable.ic_type_nature,
                R.color.type_nature,
                filter(TourismTypeKeys.NATURE)));
        sections.add(new TourismSectionModel(
                TourismTypeKeys.ADVENTURE,
                R.string.type_adventure,
                R.drawable.ic_type_adventure,
                R.color.type_adventure,
                filter(TourismTypeKeys.ADVENTURE)));
        sections.add(new TourismSectionModel(
                TourismTypeKeys.BEACH,
                R.string.type_beach,
                R.drawable.ic_type_beach,
                R.color.type_beach,
                filter(TourismTypeKeys.BEACH)));
        return sections;
    }

    private static List<DestinationModel> filter(String typeKey) {
        List<DestinationModel> list = new ArrayList<>();
        for (DestinationModel d : DESTINATIONS) {
            if (typeKey.equals(d.tourismTypeKey)) {
                list.add(d);
            }
        }
        return list;
    }

    public static List<GalleryItemModel> galleryItems() {
        List<GalleryItemModel> g = new ArrayList<>();
        g.add(new GalleryItemModel("Varanasi Aarti", "Spiritual · Ganga ghats",
                "https://images.unsplash.com/photo-1561361058-90249012043f?w=900&q=80",
                R.drawable.gallery_ghat_art));
        g.add(new GalleryItemModel("Onam Boat Race", "Festival · Kerala",
                "https://images.unsplash.com/photo-1590403676355-621c42c2ea2d?w=900&q=80",
                R.drawable.gallery_festival_art));
        g.add(new GalleryItemModel("Desert Fort", "Heritage · Rajasthan",
                "https://images.unsplash.com/photo-1524492412932-b374872b3fbb?w=900&q=80",
                R.drawable.gallery_fort_art));
        g.add(new GalleryItemModel("Tea Hills", "Nature · Western Ghats",
                "https://images.unsplash.com/photo-1587738778256-f462f843c6db?w=900&q=80",
                R.drawable.gallery_tea_art));
        g.add(new GalleryItemModel("Backwater Canoe", "Nature · Kerala",
                "https://images.unsplash.com/photo-1602216059366-3e737771eacd?w=900&q=80",
                R.drawable.gallery_backwater_art));
        g.add(new GalleryItemModel("Himalayan Trail", "Adventure · High pass",
                "https://images.unsplash.com/photo-1596401057633-f7faf9671546?w=900&q=80",
                R.drawable.gallery_mountain_art));
        g.add(new GalleryItemModel("Goa Sunset", "Beach · Konkan",
                "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?w=900&q=80",
                R.drawable.gallery_beach_art));
        g.add(new GalleryItemModel("Temple Corridor", "Heritage · Tamil Nadu",
                "https://images.unsplash.com/photo-1582510003544-4d00b7fdf743?w=900&q=80",
                R.drawable.gallery_temple_art));
        g.add(new GalleryItemModel("Yoga at Sunrise", "Wellness · Rishikesh",
                "https://images.unsplash.com/photo-1526216785914-28594c5b6a1a?w=900&q=80",
                R.drawable.gallery_yoga_art));
        g.add(new GalleryItemModel("Root Bridge", "Adventure · Meghalaya",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?w=900&q=80",
                R.drawable.gallery_bridge_art));
        g.add(new GalleryItemModel("Desert Festival", "Festival · Rajasthan",
                "https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=900&q=80",
                R.drawable.gallery_desert_art));
        g.add(new GalleryItemModel("Island Lagoon", "Beach · Andaman",
                "https://images.unsplash.com/photo-1516298773060-cab489102e76?w=900&q=80",
                R.drawable.gallery_lagoon_art));
        g.add(new GalleryItemModel("Golden Temple", "Spiritual · Amritsar",
                "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=900&q=80",
                R.drawable.gallery_temple_art));
        g.add(new GalleryItemModel("Mumbai Skyline", "Urban · Maharashtra",
                "https://images.unsplash.com/photo-1566552881569-3be4a844d225?w=900&q=80",
                R.drawable.gallery_fort_art));
        g.add(new GalleryItemModel("Rice Terraces", "Nature · Northeast",
                "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=900&q=80",
                R.drawable.gallery_tea_art));
        g.add(new GalleryItemModel("Camel Safari", "Heritage · Thar",
                "https://images.unsplash.com/photo-1548013146-72479768bada?w=900&q=80",
                R.drawable.gallery_desert_art));
        g.add(new GalleryItemModel("Houseboat Deck", "Nature · Alleppey",
                "https://images.unsplash.com/photo-1581793745862-99fde7fa73d2?w=900&q=80",
                R.drawable.gallery_backwater_art));
        g.add(new GalleryItemModel("Monsoon Hills", "Nature · Western Ghats",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=900&q=80",
                R.drawable.gallery_mountain_art));
        g.add(new GalleryItemModel("Coastal Fishing", "Beach · Kerala",
                "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=900&q=80",
                R.drawable.gallery_beach_art));
        return g;
    }

    /** First tiles for a horizontal strip on Home. */
    public static List<GalleryItemModel> homeHorizontalStrip() {
        List<GalleryItemModel> all = galleryItems();
        List<GalleryItemModel> out = new ArrayList<>();
        int n = Math.min(9, all.size());
        for (int i = 0; i < n; i++) {
            out.add(all.get(i));
        }
        return out;
    }

    /** Remaining tiles for a compact grid on Home. */
    public static List<GalleryItemModel> homeMosaicTiles() {
        List<GalleryItemModel> all = galleryItems();
        List<GalleryItemModel> out = new ArrayList<>();
        for (int i = 9; i < all.size(); i++) {
            out.add(all.get(i));
        }
        while (out.size() < 9 && !all.isEmpty()) {
            out.add(all.get(out.size() % all.size()));
        }
        return out;
    }

    /** Subset for Profile mood strip (bright, varied). */
    public static List<GalleryItemModel> profileMoodStrip() {
        List<GalleryItemModel> all = galleryItems();
        List<GalleryItemModel> out = new ArrayList<>();
        int[] idx = {1, 3, 5, 7, 11, 13, 15, 17};
        for (int i : idx) {
            if (i < all.size()) {
                out.add(all.get(i));
            }
        }
        return out;
    }
}
