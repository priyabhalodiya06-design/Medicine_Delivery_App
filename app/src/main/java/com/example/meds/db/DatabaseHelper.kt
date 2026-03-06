import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.meds.model.CategoryType
import com.example.meds.model.Customer
import com.example.meds.model.Medicine
import com.example.meds.model.Order
import com.example.meds.model.User
import kotlin.system.exitProcess


class DatabaseHelper(ctx: Context) : SQLiteOpenHelper(ctx, "meds.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE users(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                 fullName TEXT,
                email TEXT NOT NULL,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                 phone TEXT
            );
        """)
        db.execSQL("""
            CREATE TABLE medicines(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                description TEXT NOT NULL,
                price REAL NOT NULL,
                imageKey TEXT NOT NULL,
                category TEXT NOT NULL
            );
        """)
        db.execSQL("""
            CREATE TABLE cart(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                medicineId INTEGER NOT NULL,
                name TEXT NOT NULL,
                quantity INTEGER NOT NULL,
                price REAL NOT NULL
            );
        """)

        db.execSQL("""
        CREATE TABLE orders(
             id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT,
    medicineName TEXT,
    quantity INTEGER,
    totalPrice REAL,
    status TEXT,
    timestamp TEXT,
    customerName TEXT,
    customerAddress TEXT,
    customerPhone TEXT
        )
    """)
        db.execSQL("""
        CREATE TABLE customers (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT,
            address TEXT,
            phone TEXT
        )
    """)


        insertMedicine(
            Medicine(0, "Ibuprofen 200mg", "Ibuprofen is a nonsteroidal anti-inflammatory drug (NSAID) commonly used to relieve mild to moderate pain, reduce inflammation, and lower fever. It works by blocking the production of certain natural substances (prostaglandins) in your body that cause inflammation and pain", 79.0, "ibuprofen", CategoryType.PAINKILLER),
            db
        )
        insertMedicine(
            Medicine(0, "Paracetamol 500mg", "Trusted relief for fever and headaches.Paracetamol is a medicine used to treat mild to moderate pain. Paracetamol can also be used to treat fever (high temperature). It's dangerous to take more than the recommended dose of paracetamol. Paracetamol overdose can damage your liver and cause death.", 59.0, "paracetamol", CategoryType.PAINKILLER),
            db
        )
        insertMedicine(
            Medicine(0, "Cough Syrup", "Soothes sore throat and cough.This combination product is used for the temporary relief of cough, sneezing, or runny nose due to the common cold, hay fever or other upper respiratory allergies. This product contains a non-opioid cough suppressant (such as chlophedianol, dextromethorphan).", 129.0, "coughsyrup", CategoryType.COLD),
            db
        )
        insertMedicine(
            Medicine(0, "Vicks NyQuil Cold & Flu Nighttime Relief", "Acetaminophen is a pain reliever and fever reducer.Vicks NyQuil VapoCOOL nighttime cold medicine helps treat coughing, sneezing, stuffy nose, minor aches and pains, sinus congestion, sinus pressure, sore throat, headache, and fever. Use when you need fast, powerful nighttime relief from your cold symptoms so you can rest.", 100.0, "vicks", CategoryType.COLD),
            db
        )
        insertMedicine(
            Medicine(0, "Cetirizine", "antihistamine, used for allergy & cold relief.prevents and treats allergy symptoms, such as red, itchy eyes, sneezing, a runny or stuffy nose, or hives. It works by blocking histamine, a substance released by the body during an allergic reaction.", 150.0, "cetirizine", CategoryType.COLD),
            db
        )
        insertMedicine(
            Medicine(0, "Advil Ibuprofen Tablets", "Relieves pain, inflammation, and reduces fever.Ibuprofen is a nonsteroidal anti-inflammatory drug (NSAID) used to treat mild to moderate pain, and helps to relieve symptoms of arthritis (osteoarthritis, rheumatoid arthritis, or juvenile arthritis), such as inflammation, swelling, stiffness, and joint pain", 150.0, "ibuprofen400mg", CategoryType.PAINKILLER),
            db
        )

        insertMedicine(
            Medicine(0, "Tylenol Extra Strength", "Acetaminophen for effective pain and fever relief.Tylenol Extra Strength is a temporary pain reliever and fever reducer for adults and children 12 and older, containing 500mg of acetaminophen per caplet. It provides relief from headaches, backaches, minor arthritis pain, toothaches, muscle aches, and menstrual cramps, while also reducing fever", 120.0, "tylenolextrastrength", CategoryType.PAINKILLER),
            db
        )

        insertMedicine(
            Medicine(0, "Benadryl Allergy Relief", "Diphenhydramine antihistamine for sneezing, runny nose, and itchy eyes.BENADRYL® Allergy Relief is the fastest-acting allergy relief capsule*, it is th]e only brand to contain acrivastine a unique active ingredient. Acrivastine starts to work in 15 minutes and provides fast relief. It can also be taken as required (up to three times per day) so that you can take as and when you need.", 90.0, "baenadrylallergyrelief", CategoryType.ALLERGY),
            db
        )

        insertMedicine(
            Medicine(0, "Claritin Non-Drowsy Tablets", "Loratadine for 24-hour allergy relief.Claritin Non-Drowsy Tablets provide 24-hour relief from common indoor and outdoor allergy symptoms like sneezing, runny nose, and itchy, watery eyes by reducing the effects of histamine. Each tablet contains 10mg of the active ingredient loratadine, a non-drowsy antihistamine, and is suitable for adults and children aged 6 and over when taken as directed. ", 110.0, "claritinnondrowsytablets", CategoryType.ALLERGY),
            db
        )

        insertMedicine(
            Medicine(0, "Emergen-C Vitamin C Packets", "High-dose Vitamin C and electrolytes to support immune health.Emergen-C Super Orange delivers a fizzy, citrus-y burst of essential nutrients including Vitamin C and B vitamins, to help make it a super day. Ages 14 and up, one (1) packet daily. Empty contents into a glass, add 4-6 oz of water, stir. For lighter flavor, mix with more water.", 200.0, "vitamin_c_capsule", CategoryType.VITAMINS),
            db
        )

        insertMedicine(
            Medicine(0, "Centrum Multivitamin", "Daily multivitamin with essential nutrients for overall health.Centrum products are expert-designed multivitamins that work with a balanced diet to supply key nutrients that support health and wellness. Centrum's variety of gender- and age-specific products supply a full spectrum of essential and supportive nutrients.", 300.0, "centrummultivitamin", CategoryType.VITAMINS),
            db
        )

        insertMedicine(
            Medicine(0, "Neosporin Ointment", "Antibiotic ointment for minor cuts, scrapes, and burns.Neosporin Skin Ointment is a combination medicine which works by stopping the growth of infection-causing bacteria on your skin. It prevents the synthesis of essential proteins necessary for the survival of bacteria. It is effective against skin infections such as boils, impetigo, and infected hair follicles", 75.0, "neosporinointment", CategoryType.SKINCARE),
            db
        )

        insertMedicine(
            Medicine(0, "Cetaphil Moisturizing Cream", "Hydrating cream for dry and sensitive skin.Cetaphil Moisturizing Cream is primarily used to hydrate and moisturize dry, sensitive skin. It helps to bind water to the skin and prevent moisture loss, providing long-lasting relief for dry skin conditions and improving skin resilience.", 250.0, "cetaphilmoisturizingcream", CategoryType.SKINCARE),
            db
        )

        insertMedicine(
            Medicine(0, "TheraFlu Flu & Sore Throat Powder", "Multi-symptom flu relief with pain reliever, fever reducer, and decongestant.TheraFlu Flu & Sore Throat powder is a hot liquid medicine that provides temporary relief for symptoms of the common cold, flu, and allergies, including sore throat, headache, fever, nasal congestion, runny nose, body aches, and sneezing. It contains active ingredients such as acetaminophen for pain and fever, and decongestants and antihistamines to relieve congestion and runny nose", 180.0, "therafllupowder", CategoryType.FLU_RELIEF),
            db
        )

        insertMedicine(
            Medicine(0, "Tamiflu Capsules", "Antiviral medication to treat and prevent influenza.Tamiflu® is a brand of oseltamivir that comes in a capsule form. It prevents and treats infections caused by the flu virus. It slows the spread of the virus in your body to reduce the length of your symptoms. This medication isn't a replacement for the flu vaccine.", 450.0, "tamiflucapsules", CategoryType.FLU_RELIEF),
            db
        )

        insertMedicine(
            Medicine(0, "Sudafed PE Sinus Congestion", "Phenylephrine HCl for nasal congestion relief.Sudafed PE Sinus Congestion is an over-the-counter medication containing the active ingredient phenylephrine HCl (10 mg per tablet), a nasal decongestant used to temporarily relieve sinus pressure and congestion caused by the common cold, hay fever, or other respiratory allergies. It works by narrowing blood vessels in the nasal passages, which reduces swelling and makes breathing easier. ", 95.0, "sudafedpesinuscongestion", CategoryType.COLD),
            db
        )

        insertMedicine(
            Medicine(0, "Mucinex DM Extended Release", "Relieves cough and chest congestion.Mucinex® DM Extended-Release Bi-Layer Tablets. Controls cough, thins and loosens mucus. The extended-release bi-layer tablets last for 12 hours. Mucinex® DM Extended-Release Bi-Layer Tablets 4.6 out of 5 stars, average rating value.", 170.0, "mucinexdmextendedrelease", CategoryType.COLD),
            db
        )


    }


    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS cart")
        db.execSQL("DROP TABLE IF EXISTS medicines")
        db.execSQL("DROP TABLE IF EXISTS users")
        db.execSQL("DROP TABLE IF EXISTS orders")
        onCreate(db)
    }

    fun insertMedicine(med: Medicine, db: SQLiteDatabase? = null) {
        val values = ContentValues().apply {
            put("name", med.name)
            put("description", med.description)
            put("price", med.price)
            put("imageKey", med.imageKey)
            put("category", med.category.title)
        }

        if (db != null) {
            db.insert("medicines", null, values)
        } else {
            writableDatabase.insert("medicines", null, values)
        }
    }


    fun getAllMedicines(): List<Medicine> {
        val medicines = mutableListOf<Medicine>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM medicines", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val description = cursor.getString(cursor.getColumnIndexOrThrow("description"))
                val price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                val imageKey = cursor.getString(cursor.getColumnIndexOrThrow("imageKey"))
                val categoryStr = cursor.getString(cursor.getColumnIndexOrThrow("category"))

                val category = CategoryType.fromTitle(categoryStr) ?: CategoryType.ALL

                medicines.add(
                    Medicine(id, name, description, price, imageKey, category)
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return medicines
    }


    fun getMedicinesByCategory(cat: CategoryType): List<Medicine> {
        return if (cat == CategoryType.ALL) {
            getAllMedicines()
        } else {
            val medicines = mutableListOf<Medicine>()
            val db = readableDatabase
            val cursor = db.rawQuery(
                "SELECT * FROM medicines WHERE category=?",
                arrayOf(cat.title)
            )

            if (cursor.moveToFirst()) {
                do {
                    val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
                    val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                    val description = cursor.getString(cursor.getColumnIndexOrThrow("description"))
                    val price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                    val imageKey = cursor.getString(cursor.getColumnIndexOrThrow("imageKey"))
                    val categoryStr = cursor.getString(cursor.getColumnIndexOrThrow("category"))

                    val category = CategoryType.fromTitle(categoryStr) ?: CategoryType.ALL

                    medicines.add(
                        Medicine(id, name, description, price, imageKey, category)
                    )
                } while (cursor.moveToNext())
            }
            cursor.close()
            medicines
        }
    }
    fun addToCart(medicine: Medicine?,qty: Int = 1) {
        val db = writableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM cart WHERE medicineId = ?",
            arrayOf(medicine?.id.toString())
        )

        if (cursor.moveToFirst()) {

            val existingQty = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"))
            val values = ContentValues().apply {
                put("quantity", existingQty + qty)
            }
            db.update("cart", values, "medicineId=?", arrayOf(medicine?.id.toString()))
        } else {

            val values = ContentValues().apply {
                put("medicineId", medicine?.id)
                put("name",medicine?.name)
                put("quantity", qty)
                put("price", medicine?.price)
            }
            db.insert("cart", null, values)
        }
        cursor.close()
    }
    fun getMedicineById(id: Long): Medicine? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM medicines WHERE id=?", arrayOf(id.toString()))
        var medicine: Medicine? = null

        if (cursor.moveToFirst()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
            val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
            val description = cursor.getString(cursor.getColumnIndexOrThrow("description"))
            val price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
            val imageKey = cursor.getString(cursor.getColumnIndexOrThrow("imageKey"))
            val categoryStr = cursor.getString(cursor.getColumnIndexOrThrow("category"))

            val category = CategoryType.fromTitle(categoryStr) ?: CategoryType.ALL


            medicine = Medicine(id, name, description, price, imageKey, category)
        }
        cursor.close()
        return medicine
    }

    fun addMedicine(name: String, desc: String,  image: String, category: String, price: Double): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("description", desc)
            put("imageKey", image)
            put("category", category)
            put("price", price)
        }
        return db.insert("medicines", null, values)
    }
    fun insertOrder(    username: String,
                        medicineName: String,
                        quantity: Int,
                        totalPrice: Double,
                        customerName: String,
                        customerAddress: String,
                        customerPhone: String,
                        status: String = "Pending",
                        timestamp: String = System.currentTimeMillis().toString()): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("username", username)
            put("medicineName", medicineName)
            put("quantity", quantity)
            put("totalPrice", totalPrice)
            put("customerName", customerName)
            put("customerAddress", customerAddress)
            put("customerPhone", customerPhone)
            put("status", status)
            put("timestamp", timestamp)

        }
        return db.insert("orders", null, values)
    }

    fun getAllOrders(): List<Order> {
        val orders = mutableListOf<Order>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM orders ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val medicineName = cursor.getString(cursor.getColumnIndexOrThrow("medicineName"))
                val quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"))
                val totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow("totalPrice"))
                val customerName = cursor.getString(cursor.getColumnIndexOrThrow("customerName"))
                val customerPhone = cursor.getString(cursor.getColumnIndexOrThrow("customerPhone"))

                orders.add(Order(
                    id,
                    medicineName,
                    quantity,
                    totalPrice,
                    customerName,
                    customerPhone))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return orders
    }
    fun insertCustomer(name: String, address: String, phone: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("address", address)
            put("phone", phone)
        }
        return db.insert("customers", null, values)
    }
    fun getAllCustomers(): List<Customer> {
        val list = mutableListOf<Customer>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM customers", null)
        while (cursor.moveToNext()) {
            list.add(
                Customer(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    address = cursor.getString(cursor.getColumnIndexOrThrow("address")),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"))
                )
            )
        }
        cursor.close()
        return list
    }
    fun getAllUsers(): List<User> {
        val users = mutableListOf<User>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT id, fullName, email, username, password, phone FROM users",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                users.add(
                    User(
                        id = cursor.getLong(0),
                        fullName = cursor.getString(1),
                        email = cursor.getString(2),
                        username = cursor.getString(3),
                        password = cursor.getString(4),
                        phone = cursor.getString(5)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return users
    }
    fun insertUser(fullName: String, email: String, username: String, password: String, phone: String) {
        val db = writableDatabase
        val stmt = db.compileStatement(
            "INSERT INTO users (fullName, email, username, password, phone) VALUES (?, ?, ?, ?, ?)"
        )
        stmt.bindString(1, fullName)
        stmt.bindString(2, email)
        stmt.bindString(3, username)
        stmt.bindString(4, password)
        stmt.bindString(5, phone)
        stmt.executeInsert()
    }
    fun countUsers(): Int {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM users", null)
        var count = 0
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0)
        }
        cursor.close()
        return count
    }




}

