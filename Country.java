class Country{
	public static String[] getStates(String country){
		if(country == "india"){
			String[] indianStates={ "Andhra Pradesh", "Arunachal Pradesh", "Assam",
			"Bihar", "Chhattisgarh",  "Goa", "Gujarat", "Haryana", "Himachal Pradesh", 
			"Jharkhand", "Karnataka", "Kerala", "Madhya Pradesh", "Maharashtra", "Manipur",
    "Meghalaya", "Mizoram", "Nagaland", "Odisha", "Punjab",
    "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura",
    "Uttar Pradesh", "Uttarakhand", "West Bengal"
};
		return indianStates;
			
			
		}else if(country == "united states"){
			String[] usStates = {
    "Alabama", "Alaska", "Arizona", "Arkansas", "California",
    "Colorado", "Connecticut", "Delaware", "Florida", "Georgia",
    "Hawaii", "Idaho", "Illinois", "Indiana", "Iowa",
    "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland",
    "Massachusetts", "Michigan", "Minnesota", "Mississippi", "Missouri",
    "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey",
    "New Mexico", "New York", "North Carolina", "North Dakota", "Ohio",
    "Oklahoma", "Oregon", "Pennsylvania", "Rhode Island", "South Carolina",
    "South Dakota", "Tennessee", "Texas", "Utah", "Vermont",
    "Virginia", "Washington", "West Virginia", "Wisconsin", "Wyoming"
};
		return usStates;
		
		}else if(country=="Australia"){
			String[] australianStates = {
    "New South Wales", "Victoria", "Queensland", "South Australia", "Western Australia",
    "Tasmania", "Australian Capital Territory", "Northern Territory"
};
			return australianStates;
			
		}else if(country=="canada"){
			String[] canadianProvinces = {
    "Alberta", "British Columbia", "Manitoba", "New Brunswick", "Newfoundland and Labrador",
    "Nova Scotia", "Ontario", "Prince Edward Island", "Quebec", "Saskatchewan",
    "Northwest Territories", "Nunavut", "Yukon"
};
         return canadianProvinces;

			
		}else if(country=="germany"){
			String[] germanStates = {
    "Baden-Württemberg", "Bavaria", "Berlin", "Brandenburg", "Bremen",
    "Hamburg", "Hesse", "Lower Saxony", "Mecklenburg-Vorpommern", "North Rhine-Westphalia",
    "Rhineland-Palatinate", "Saarland", "Saxony", "Saxony-Anhalt", "Schleswig-Holstein",
    "Thuringia"
};
        return germanStates;
	
		}else if(country=="brazil"){
			String[] brazilStates = {
    "Acre", "Alagoas", "Amapa", "Amazonas", "Bahia",
    "Ceara", "Distrito Federal", "Espirito Santo", "Goias", "Maranhao",
    "Mato Grosso", "Mato Grosso do Sul", "Minas Gerais", "Para", "Paraiba",
    "Parana", "Pernambuco", "Piaui", "Rio de Janeiro", "Rio Grande do Norte",
    "Rio Grande do Sul", "Rondonia", "Roraima", "Santa Catarina", "Sao Paulo",
    "Sergipe", "Tocantins"
};

        return brazilStates;
				
		}else if(country=="mexico"){
			String[] mexicoStates = {
    "Aguascalientes", "Baja California", "Baja California Sur", "Campeche", "Chiapas",
    "Chihuahua", "Coahuila", "Colima", "Durango", "Guanajuato",
    "Guerrero", "Hidalgo", "Jalisco", "Mexico", "Michoacan",
    "Morelos", "Nayarit", "Nuevo Leon", "Oaxaca", "Puebla",
    "Queretaro", "Quintana Roo", "San Luis Potosi", "Sinaloa", "Sonora",
    "Tabasco", "Tamaulipas", "Tlaxcala", "Veracruz", "Yucatan",
    "Zacatecas", "Mexico City"
};
			
		return mexicoStates;	
	
		}else if(country=="malaysia"){
			String[] malaysiaStates = {
    "Johor", "Kedah", "Kelantan", "Malacca", "Negeri Sembilan",
    "Pahang", "Penang", "Perak", "Perlis", "Sabah",
    "Sarawak", "Selangor", "Terengganu", "Kuala Lumpur", "Labuan",
    "Putrajaya"
};

         return malaysiaStates;
			
		}else if(country=="nigeria"){
			
			String[] nigeriaStates = {
    "Abia", "Adamawa", "Akwa Ibom", "Anambra", "Bauchi",
    "Bayelsa", "Benue", "Borno", "Cross River", "Delta",
    "Ebonyi", "Edo", "Ekiti", "Enugu", "Gombe",
    "Imo", "Jigawa", "Kaduna", "Kano", "Katsina",
    "Kebbi", "Kogi", "Kwara", "Lagos", "Nasarawa",
    "Niger", "Ogun", "Ondo", "Osun", "Oyo",
    "Plateau", "Rivers", "Sokoto", "Taraba", "Yobe",
    "Zamfara", "Federal Capital Territory"
};
      return nigeriaStates;
	  
		}else if(country=="south Africa"){
			String[] southAfricaProvinces = {
    "Eastern Cape", "Free State", "Gauteng", "KwaZulu-Natal", "Limpopo",
    "Mpumalanga", "Northern Cape", "North West", "Western Cape"
};
			
		return southAfricaProvinces;	
			
		}else if(country=="rusia"){
			String[] russianStates = {
    "Adygea", "Altai Republic", "Bashkortostan", "Buryatia", "Chechnya",
    "Chuvashia", "Crimea", "Dagestan", "Ingushetia", "Kabardino-Balkaria",
    "Kalmykia", "Karachay-Cherkessia", "Karelia", "Khakassia", "Komi",
    "Mari El", "Mordovia", "North Ossetia-Alania", "Sakha", "Tatarstan",
    "Tuva", "Udmurtia", "Altai Krai", "Kamchatka Krai", "Khabarovsk Krai",
    "Krasnodar Krai", "Krasnoyarsk Krai", "Perm Krai", "Primorsky Krai", "Stavropol Krai",
    "Zabaykalsky Krai", "Amur Oblast", "Arkhangelsk Oblast", "Astrakhan Oblast", "Belgorod Oblast",
    "Bryansk Oblast", "Chelyabinsk Oblast", "Irkutsk Oblast", "Ivanovo Oblast", "Kaliningrad Oblast",
    "Kaluga Oblast", "Kemerovo Oblast", "Kirov Oblast", "Kostroma Oblast", "Kurgan Oblast",
    "Kursk Oblast", "Leningrad Oblast", "Lipetsk Oblast", "Magadan Oblast", "Moscow Oblast",
    "Murmansk Oblast", "Nizhny Novgorod Oblast", "Novgorod Oblast", "Novosibirsk Oblast", "Omsk Oblast",
    "Orenburg Oblast", "Oryol Oblast", "Penza Oblast", "Pskov Oblast", "Rostov Oblast",
    "Ryazan Oblast", "Sakhalin Oblast", "Samara Oblast", "Saratov Oblast", "Smolensk Oblast",
    "Sverdlovsk Oblast", "Tambov Oblast", "Tomsk Oblast", "Tula Oblast", "Tver Oblast",
    "Tyumen Oblast", "Ulyanovsk Oblast", "Vladimir Oblast", "Volgograd Oblast", "Vologda Oblast",
    "Voronezh Oblast", "Yaroslavl Oblast", "Moscow", "Saint Petersburg", "Sevastopol",
    "Jewish Autonomous Oblast", "Nenets Autonomous Okrug", "Khanty-Mansi Autonomous Okrug",
    "Chukotka Autonomous Okrug", "Yamalo-Nenets Autonomous Okrug"
};

		return russianStates;	
			
			
		}else if(country=="china"){
			String[] chinaStates = {
    "Anhui", "Beijing", "Chongqing", "Fujian", "Gansu",
    "Guangdong", "Guangxi", "Guizhou", "Hainan", "Hebei",
    "Heilongjiang", "Henan", "Hong Kong", "Hubei", "Hunan",
    "Inner Mongolia", "Jiangsu", "Jiangxi", "Jilin", "Liaoning",
    "Macau", "Ningxia", "Qinghai", "Shaanxi", "Shandong",
    "Shanghai", "Shanxi", "Sichuan", "Tianjin", "Tibet",
    "Xinjiang", "Yunnan", "Zhejiang", "Taiwan"
};
			
		return chinaStates;	
		
		}else if(country=="japan"){
			String[] japanStates = {
    "Aichi", "Akita", "Aomori", "Chiba", "Ehime",
    "Fukui", "Fukuoka", "Fukushima", "Gifu", "Gunma",
    "Hiroshima", "Hokkaido", "Hyogo", "Ibaraki", "Ishikawa",
    "Iwate", "Kagawa", "Kagoshima", "Kanagawa", "Kochi",
    "Kumamoto", "Kyoto", "Mie", "Miyagi", "Miyazaki",
    "Nagano", "Nagasaki", "Nara", "Niigata", "Oita",
    "Okayama", "Okinawa", "Osaka", "Saga", "Saitama",
    "Shiga", "Shimane", "Shizuoka", "Tochigi", "Tokushima",
    "Tokyo", "Tottori", "Toyama", "Wakayama", "Yamagata",
    "Yamaguchi", "Yamanashi"
};

		return japanStates;	
			
			
		}else if(country=="france"){
			String[] franceStates = {
    "Auvergne-Rhone-Alpes", "Bourgogne-Franche-Comte", "Brittany", "Centre-Val de Loire", "Corsica",
    "Grand Est", "Hauts-de-France", "Ile-de-France", "Normandy", "Nouvelle-Aquitaine",
    "Occitanie", "Pays de la Loire", "Provence-Alpes-Cote d'Azur", "Guadeloupe", "French Guiana",
    "Martinique", "Mayotte", "Reunion"
};
			
		return franceStates;	
			
		
		}else if(country=="italy"){
			String[] italyStates = {
    "Abruzzo", "Aosta Valley", "Apulia", "Basilicata", "Calabria",
    "Campania", "Emilia-Romagna", "Friuli Venezia Giulia", "Lazio", "Liguria",
    "Lombardy", "Marche", "Molise", "Piedmont", "Sardinia",
    "Sicily", "Trentino-Alto Adige", "Tuscany", "Umbria", "Veneto"
};
		return italyStates;	
			
		}else if(country=="spain"){
			String[] spainStates = {
    "Andalusia", "Aragon", "Asturias", "Balearic Islands", "Basque Country",
    "Canary Islands", "Cantabria", "Castile and Leon", "Castile-La Mancha", "Catalonia",
    "Extremadura", "Galicia", "La Rioja", "Community of Madrid", "Region of Murcia",
    "Navarre", "Valencian Community", "Ceuta", "Melilla"
};
			
		return spainStates;	
			
			
		}else if(country=="UK"){
			String[] unitedKingdomStates = {
    "England",
    "Scotland",
    "Wales",
    "Northern Ireland"
};
			
	return unitedKingdomStates;		
			
			
		}else if(country=="pakistan"){
			String[] pakistanStates = {
    "Punjab", "Sindh", "Khyber Pakhtunkhwa", "Balochistan", "Islamabad Capital Territory",
    "Azad Jammu and Kashmir", "Gilgit-Baltistan"
};
		return pakistanStates;	
			
			
		}else if(country=="bangladesh"){
			String[] bangladeshStates = {
    "Barisal", "Chattogram", "Dhaka", "Khulna", "Mymensingh",
    "Rajshahi", "Rangpur", "Sylhet"
};
			
		return bangladeshStates;	
			
		}else if(country=="srilanka"){
			String[] sriLankaStates = {
    "Central", "Eastern", "Northern", "North Central", "North Western",
    "Sabaragamuwa", "Southern", "Uva", "Western"
};
		return sriLankaStates;	
			
		}else if(country=="nepal"){
			String[] nepalStates = {
    "Koshi", "Madhesh", "Bagmati", "Gandaki", "Lumbini",
    "Karnali", "Sudurpashchim"
};
		return nepalStates;	
			
		}else if(country=="bhutan"){
			String[] bhutanStates = {
    "Bumthang", "Chhukha", "Dagana", "Gasa", "Haa",
    "Lhuentse", "Mongar", "Paro", "Pemagatshel", "Punakha",
    "Samdrup Jongkhar", "Samtse", "Sarpang", "Thimphu", "Trashigang",
    "Trashiyangtse", "Trongsa", "Tsirang", "Wangdue Phodrang", "Zhemgang"
};
		
        return bhutanStates;		
			
			
		}else if(country=="afghanistan"){
			String[] afghanistanStates = {
    "Badakhshan", "Badghis", "Baghlan", "Balkh", "Bamyan",
    "Daykundi", "Farah", "Faryab", "Ghazni", "Ghor",
    "Helmand", "Herat", "Jowzjan", "Kabul", "Kandahar",
    "Kapisa", "Khost", "Kunar", "Kunduz", "Laghman",
    "Logar", "Nangarhar", "Nimruz", "Nuristan", "Paktia",
    "Paktika", "Panjshir", "Parwan", "Samangan", "Sar-e Pol",
    "Takhar", "Urozgan", "Wardak", "Zabul"
};
		return afghanistanStates;	
			
		}else if(country=="soudi arabia"){
			String[] saudiArabiaStates = {
    "Riyadh", "Makkah", "Madinah", "Eastern Province", "Asir",
    "Al-Qassim", "Tabuk", "Hail", "Northern Borders", "Jazan",
    "Najran", "Al-Bahah", "Al-Jawf"
};
		return saudiArabiaStates;	
			
		}else if(country=="united Arab Emirates"){
			String[] unitedArabEmiratesStates = {
    "Abu Dhabi", "Ajman", "Dubai", "Fujairah", "Ras Al Khaimah",
    "Sharjah", "Umm Al Quwain"
};
			
		return unitedArabEmiratesStates;	
			
			
		}else if(country=="turkey"){
			
			String[] turkeyStates = {
    "Adana", "Adiyaman", "Afyonkarahisar", "Agri", "Aksaray",
    "Amasya", "Ankara", "Antalya", "Ardahan", "Artvin",
    "Aydin", "Balikesir", "Bartin", "Batman", "Bayburt",
    "Bilecik", "Bingol", "Bitlis", "Bolu", "Burdur",
    "Bursa", "Canakkale", "Cankiri", "Corum", "Denizli",
    "Diyarbakir", "Duzce", "Edirne", "Elazig", "Erzincan",
    "Erzurum", "Eskisehir", "Gaziantep", "Giresun", "Gumushane",
    "Hakkari", "Hatay", "Igdir", "Isparta", "Istanbul",
    "Izmir", "Kahramanmaras", "Karabuk", "Karaman", "Kars",
    "Kastamonu", "Kayseri", "Kilis", "Kirikkale", "Kirklareli",
    "Kirsehir", "Kocaeli", "Konya", "Kutahya", "Malatya",
    "Manisa", "Mardin", "Mersin", "Mugla", "Mus",
    "Nevsehir", "Nigde", "Ordu", "Osmaniye", "Rize",
    "Sakarya", "Samsun", "Sanliurfa", "Siirt", "Sinop",
    "Sivas", "Sirnak", "Tekirdag", "Tokat", "Trabzon",
    "Tunceli", "Usak", "Van", "Yalova", "Yozgat",
    "Zonguldak"
};

       return turkeyStates;
	   
		}else if(country=="southKoreaStates"){
			String[] southKoreaStates = {
    "Seoul","Busan","Daegu", "Incheon", "Gwangju",
    "Daejeon","Ulsan", "Sejong", "Gyeonggi" , "Gangwon",  "North Chungcheong",
    "South Chungcheong","North Jeolla", "South Jeolla", "North Gyeongsang", "South Gyeongsang",
    "Jeju"
};
		return southKoreaStates;	
			
		}else if(country == "indonesia"){
			String[] indonesiaStates = {
    "Aceh", "North Sumatra", "West Sumatra", "Riau", "Riau Islands",
    "Jambi", "South Sumatra", "Bengkulu", "Lampung", "Bangka Belitung Islands",
    "Jakarta", "West Java", "Central Java", "East Java", "Banten",
    "Yogyakarta", "Bali", "West Nusa Tenggara", "East Nusa Tenggara", "West Kalimantan",
    "Central Kalimantan", "South Kalimantan", "East Kalimantan", "North Kalimantan", "North Sulawesi",
    "Central Sulawesi", "South Sulawesi", "Southeast Sulawesi", "Gorontalo", "West Sulawesi",
    "Maluku", "North Maluku", "West Papua", "Southwest Papua", "Papua"
};
			return indonesiaStates;
			
		}else if(country=="philippines"){
			String[] philippinesStates = {
    "Abra", "Agusan del Norte", "Agusan del Sur", "Aklan", "Albay",
    "Antique", "Apayao", "Aurora", "Basilan", "Bataan",
    "Batanes", "Batangas", "Benguet", "Biliran", "Bohol",
    "Bukidnon", "Bulacan", "Cagayan", "Camarines Norte", "Camarines Sur",
    "Camiguin", "Capiz", "Catanduanes", "Cavite", "Cebu",
    "Cotabato", "Davao de Oro", "Davao del Norte", "Davao del Sur", "Davao Occidental",
    "Davao Oriental", "Dinagat Islands", "Eastern Samar", "Guimaras", "Ifugao",
    "Ilocos Norte", "Ilocos Sur", "Iloilo", "Isabela", "Kalinga",
    "La Union", "Laguna", "Lanao del Norte", "Lanao del Sur", "Leyte",
    "Maguindanao del Norte", "Maguindanao del Sur", "Marinduque", "Masbate", "Misamis Occidental",
    "Misamis Oriental", "Mountain Province", "Negros Occidental", "Negros Oriental", "Northern Samar",
    "Nueva Ecija", "Nueva Vizcaya", "Occidental Mindoro", "Oriental Mindoro", "Palawan",
    "Pampanga", "Pangasinan", "Quezon", "Quirino", "Rizal",
    "Romblon", "Samar", "Sarangani", "Siquijor", "Sorsogon",
    "South Cotabato", "Southern Leyte", "Sultan Kudarat", "Sulu", "Surigao del Norte",
    "Surigao del Sur", "Tarlac", "Tawi-Tawi", "Zambales", "Zamboanga del Norte",
    "Zamboanga del Sur", "Zamboanga Sibugay"
};
			return philippinesStates;
			
		}else if(country=="thailand"){
			
			String[] thailandStates = {
    "Amnat Charoen", "Ang Thong", "Bangkok", "Bueng Kan", "Buriram",
    "Chachoengsao", "Chai Nat", "Chaiyaphum", "Chanthaburi", "Chiang Mai",
    "Chiang Rai", "Chon Buri", "Chumphon", "Kalasin", "Kamphaeng Phet",
    "Kanchanaburi", "Khon Kaen", "Krabi", "Lampang", "Lamphun",
    "Loei", "Lopburi", "Mae Hong Son", "Maha Sarakham", "Mukdahan",
    "Nakhon Nayok", "Nakhon Pathom", "Nakhon Phanom", "Nakhon Ratchasima", "Nakhon Sawan",
    "Nakhon Si Thammarat", "Nan", "Narathiwat", "Nong Bua Lamphu", "Nong Khai",
    "Nonthaburi", "Pathum Thani", "Pattani", "Phang Nga", "Phatthalung",
    "Phayao", "Phetchabun", "Phetchaburi", "Phichit", "Phitsanulok",
    "Phra Nakhon Si Ayutthaya", "Phrae", "Phuket", "Prachin Buri", "Prachuap Khiri Khan",
    "Ranong", "Ratchaburi", "Rayong", "Roi Et", "Sa Kaeo",
    "Sakon Nakhon", "Samut Prakan", "Samut Sakhon", "Samut Songkhram", "Saraburi",
    "Satun", "Sing Buri", "Sisaket", "Songkhla", "Sukhothai",
    "Suphan Buri", "Surat Thani", "Surin", "Tak", "Trang",
    "Trat", "Ubon Ratchathani", "Udon Thani", "Uthai Thani", "Uttaradit",
    "Yala", "Yasothon"
};

       return thailandStates;
	   
		}else if(country=="vietnam"){
			
			String[] vietnamStates = {
    "An Giang", "Ba Ria–Vung Tau", "Bac Giang", "Bac Kan", "Bac Lieu",
    "Bac Ninh", "Ben Tre", "Binh Dinh", "Binh Duong", "Binh Phuoc",
    "Binh Thuan", "Ca Mau", "Cao Bang", "Dak Lak", "Dak Nong",
    "Dien Bien", "Dong Nai", "Dong Thap", "Gia Lai", "Ha Giang",
    "Ha Nam", "Ha Tinh", "Hai Duong", "Hau Giang", "Hoa Binh",
    "Hung Yen", "Khanh Hoa", "Kien Giang", "Kon Tum", "Lai Chau",
    "Lam Dong", "Lang Son", "Lao Cai", "Long An", "Nam Dinh",
    "Nghe An", "Ninh Binh", "Ninh Thuan", "Phu Tho", "Phu Yen",
    "Quang Binh", "Quang Nam", "Quang Ngai", "Quang Ninh", "Quang Tri",
    "Soc Trang", "Son La", "Tay Ninh", "Thai Binh", "Thai Nguyen",
    "Thanh Hoa", "Thua Thien Hue", "Tien Giang", "Tra Vinh", "Tuyen Quang",
    "Vinh Long", "Vinh Phuc", "Yen Bai",
    "Can Tho", "Da Nang", "Hai Phong", "Hanoi", "Ho Chi Minh City"
};
        return vietnamStates;
		
		}else if(country=="myanmar"){
			String[] myanmarStates = {
    "Ayeyarwady", "Bago", "Chin", "Kachin", "Kayah",
    "Kayin", "Mon", "Rakhine", "Sagaing", "Shan",
    "Tanintharyi", "Magway", "Mandalay", "Naypyidaw"
};
		return myanmarStates;	
			
		}else if(country=="cambodia"){
			String[] cambodiaStates = {
    "Banteay Meanchey", "Battambang", "Kampong Cham", "Kampong Chhnang", "Kampong Speu",
    "Kampong Thom", "Kampot", "Kandal", "Kep", "Koh Kong",
    "Kratie", "Mondulkiri", "Oddar Meanchey", "Pailin", "Preah Sihanouk",
    "Preah Vihear", "Pursat", "Prey Veng", "Ratanakiri", "Siem Reap",
    "Stung Treng", "Svay Rieng", "Takeo", "Tbong Khmum", "Phnom Penh"
};
			
		return cambodiaStates;	
			
		}else if(country=="laos"){
			
			String[] laosStates = {
    "Attapeu", "Bokeo", "Bolikhamxay", "Champasak", "Houaphanh",
    "Khammouane", "Luang Namtha", "Luang Prabang", "Oudomxay", "Phongsaly",
    "Salavan", "Savannakhet", "Sekong", "Vientiane Province", "Vientiane Capital",
    "Xaisomboun", "Xayaburi", "Xiangkhouang"
};
      return laosStates;
	  
		}else if(country=="mongolia"){
			
			String[] mongoliaStates = {
    "Arkhangai", "Bayan-Ölgii", "Bayankhongor", "Bulgan", "Darkhan-Uul",
    "Dornod", "Dornogovi", "Dundgovi", "Govi-Altai", "Govisümber",
    "Khentii", "Khovd", "Khövsgöl", "Ömnögovi", "Orkhon",
    "Övörkhangai", "Selenge", "Sükhbaatar", "Töv", "Uvs",
    "Zavkhan", "Ulaanbaatar"
	
};
        return mongoliaStates;
		
		}else if(country=="singapore"){
			String[] singaporeStates = {
    "Central Region", "East Region",  "North Region","North-East Region", "West Region"};
			
			return singaporeStates;
			
		}else if(country == "brunei"){
		
			String[] bruneiStates = {"Belait",  "Brunei-Muara",  "Temburong", "Tutong"};
			 return bruneiStates;
			 
		}else if(country=="maldives"){
			
			String[] maldivesStates = {
    "Addu City", "Baa Atoll", "Dhaalu Atoll", "Faafu Atoll", "Gaafu Alif Atoll",
    "Gaafu Dhaalu Atoll", "Gnaviyani Atoll", "Haa Alif Atoll", "Haa Dhaalu Atoll",
    "Kaafu Atoll", "Laamu Atoll", "Lhaviyani Atoll", "Maale",
    "Meemu Atoll", "Noonu Atoll", "Raa Atoll", "Shaviyani Atoll",
    "Thaa Atoll", "Vaavu Atoll"
};
       return maldivesStates;
	   
		}else if(country=="bahrai"){
			
			String[] bahrainStates = {
    "Capital Governorate",
    "Muharraq Governorate",
    "Northern Governorate",
    "Southern Governorate"
};
    
       return bahrainStates;
	   
		}else if(country=="oman"){
			
			String[] omanStates = {
    "Ad Dakhiliyah", "Ad Dhahirah", "Al Batinah North", "Al Batinah South",
    "Al Buraimi", "Al Wusta", "Ash Sharqiyah North", "Ash Sharqiyah South",
    "Dhofar", "Musandam", "Muscat"
};
      return omanStates;
	  
		}else if(country=="qatar"){
			
			String[] qatarStates = { "Al Daayen", "Al Khor", "Al Rayyan", "Al Shamal",
                            "Al Shahaniya", "Al Wakrah","Doha", "Umm Salal"};
			return qatarStates;
			
		}else if(country=="kuwait"){
			String[] kuwaitStates = {"Al Ahmadi","Al Asimah","Al Farwaniyah","Al Jahra","Hawalli","Mubarak Al-Kabeer"};
			
			return kuwaitStates;
			
		}else if(country=="lebanon"){
			String[] lebanonStates = {
    "Akkar", "Baalbek-Hermel", "Beirut", "Beqaa", "Mount Lebanon",
    "Nabatieh", "North Governorate", "South Governorate"
};
		return lebanonStates;	
			
			
		}else if(country=="jordan"){
			
			String[] jordanStates = {
    "Ajloun", "Amman", "Aqaba", "Balqa", "Irbid",
    "Jerash", "Karak", "Ma'an", "Madaba", "Mafraq",
    "Tafilah", "Zarqa"
};
		return jordanStates;
		
		}else if(country=="israel"){
			String[] israelStates = {
    "Central District", "Haifa District", "Jerusalem District",
    "Northern District", "Southern District", "Tel Aviv District"
};
		return israelStates;	
			
			
		}else if(country=="iran"){
			String[] iranStates = {
    "Alborz", "Ardabil", "Bushehr", "Chaharmahal and Bakhtiari", "East Azerbaijan",
    "Fars", "Gilan", "Golestan", "Hamadan", "Hormozgan",
    "Ilam", "Isfahan", "Kerman", "Kermanshah", "Khuzestan",
    "Kohgiluyeh and Boyer-Ahmad", "Kurdistan", "Lorestan", "Markazi",
    "Mazandaran", "North Khorasan", "Qazvin", "Qom", "Razavi Khorasan",
    "Semnan", "Sistan and Baluchestan", "South Khorasan", "Tehran",
    "West Azerbaijan", "Yazd", "Zanjan"
};
		return iranStates;	
			
		}else if(country=="iraq"){
			String[] iraqStates = {
    "Al Anbar", "Al Muthanna", "Al-Qadisiyyah", "Babylon", "Baghdad",
    "Basra", "Dhi Qar", "Diyala", "Duhok", "Erbil",
    "Karbala", "Kirkuk", "Maysan", "Najaf", "Nineveh",
    "Saladin", "Sulaymaniyah", "Wasit"
};
			return iraqStates;
			
		}else if(country=="syria"){
			String[] syriaStates = {
    "Aleppo", "Damascus", "Daraa", "Deir ez-Zor", "Hama",
    "Hasakah", "Homs", "Idlib", "Latakia", "Quneitra",
    "Raqqa", "Rif Dimashq", "As-Suwayda", "Tartus"
};
			
		return syriaStates;
		
		}else if(country=="yemen"){
			
			String[] yemenStates = {
    "Abyan", "Aden", "Al Bayda", "Al Hudaydah", "Al Jawf",
    "Amran", "Dhamar", "Hadhramaut", "Hajjah", "Ibb",
    "Lahij", "Ma'rib", "Raymah", "Saada", "Sana'a",
    "Shabwah", "Socotra", "Taiz"
};
      return yemenStates;
	  
		}else if(country=="egypt"){
			String[] egyptStates = {
    "Alexandria", "Aswan", "Asyut", "Beheira", "Beni Suef",
    "Cairo", "Dakahlia", "Damietta", "Faiyum", "Gharbia",
    "Giza", "Ismailia", "Kafr El Sheikh", "Luxor", "Matrouh",
    "Minya", "Monufia", "New Valley", "North Sinai", "Port Said",
    "Qalyubia", "Qena", "Red Sea", "Sharqia", "Sohag",
    "South Sinai", "Suez"
};
			
			return egyptStates;
			
		}else if(country=="libya"){
			
			String[] libyaStates = {
    "Al Wahat", "Benghazi", "Derna", "Ghat", "Jabal al Gharbi",
    "Jufra", "Kufra", "Marj", "Misrata", "Murzuq",
    "Nalut", "Nuqat al Khams", "Sabha", "Sirte", "Tripoli",
    "Wadi al Hayaa", "Wadi al Shatii", "Zawiya"
};
			
		return libyaStates;
		
		}else if(country=="tunisia"){
			
			String[] tunisiaStates = {
    "Ariana", "Beja", "Ben Arous", "Bizerte", "Gabes",
    "Gafsa", "Jendouba", "Kairouan", "Kasserine", "Kebili",
    "Kef", "Mahdia", "Manouba", "Medenine", "Monastir",
    "Nabeul", "Sfax", "Sidi Bouzid", "Siliana", "Sousse",
    "Tataouine", "Tozeur", "Tunis", "Zaghouan"
};
			
			return tunisiaStates;
			
		}else if(country=="algeria"){
			
			String[] algeriaStates = {
    "Adrar", "Chlef", "Laghouat", "Oum El Bouaghi", "Batna",
    "Bejaia", "Biskra", "Bechar", "Blida", "Bouira",
    "Tamanrasset", "Tebessa", "Tlemcen", "Tiaret", "Tizi Ouzou"
};
       return algeriaStates;
	   
		}else if(country=="moroco"){
			String[] moroccoStates = {
    "Beni Mellal-Khenifra", "Casablanca-Settat", "Dakhla-Oued Ed-Dahab",
    "Draa-Tafilalet", "Fes-Meknes", "Guelmim-Oued Noun",
    "Laayoune-Sakia El Hamra", "Marrakesh-Safi", "Oriental",
    "Rabat-Sale-Kenitra", "Souss-Massa", "Tanger-Tetouan-Al Hoceima"
};

       return moroccoStates;
		
		}else if(country=="sudan"){
			String[] sudanStates = {
    "Blue Nile", "Central Darfur", "East Darfur", "Gedaref", "Gezira",
    "Kassala", "Khartoum", "North Darfur", "North Kordofan", "Northern",
    "Red Sea", "River Nile", "Sennar", "South Darfur", "South Kordofan",
    "West Darfur", "West Kordofan", "White Nile"
};
		return sudanStates;	
			
		}else if(country=="ethiopia"){
			String[] ethiopiaStates = {
    "Addis Ababa", "Afar", "Amhara", "Benishangul-Gumuz", "Dire Dawa",
    "Gambela", "Harari", "Oromia", "Sidama", "Somali",
    "South Ethiopia", "South West Ethiopia Peoples", "Tigray",
    "Central Ethiopia"
};
		return ethiopiaStates;	
			
		}else if(country=="kenya"){
			
			
			String[] kenyaStates = {
    "Baringo", "Bomet", "Bungoma", "Busia", "Elgeyo-Marakwet",
    "Embu", "Garissa", "Homa Bay", "Isiolo", "Kajiado",
    "Kakamega", "Kericho", "Kiambu", "Kilifi", "Kirinyaga",
    "Kisii", "Kisumu", "Kitui", "Kwale", "Laikipia",
    "Lamu", "Machakos", "Makueni", "Mandera", "Marsabit",
    "Meru", "Migori", "Mombasa", "Murang'a", "Nairobi",
    "Nakuru", "Nandi", "Narok", "Nyamira", "Nyandarua",
    "Nyeri", "Samburu", "Siaya", "Taita-Taveta", "Tana River",
    "Tharaka-Nithi", "Trans Nzoia", "Turkana", "Uasin Gishu",
    "Vihiga", "Wajir", "West Pokot"
};
       return kenyaStates;
	   
		}else if(country=="tanzania"){
			
			
			String[] tanzaniaStates = {
    "Arusha", "Dar es Salaam", "Dodoma", "Geita", "Iringa",
    "Kagera", "Katavi", "Kigoma", "Kilimanjaro", "Lindi",
    "Manyara", "Mara", "Mbeya", "Morogoro", "Mtwara",
    "Mwanza", "Njombe", "Pemba North", "Pemba South",
    "Rukwa", "Ruvuma", "Shinyanga", "Simiyu", "Singida",
    "Songwe", "Tabora", "Tanga", "Zanzibar North",
    "Zanzibar South", "Zanzibar West"
};

          return tanzaniaStates;
		  
		}else if(country=="uganda"){
			String[] ugandaStates = {
    "Abim", "Adjumani", "Agago", "Alebtong", "Amolatar",
    "Amudat", "Amuria", "Amuru", "Apac", "Arua",
    "Budaka", "Bugiri", "Bundibugyo", "Bushenyi", "Busia",
    "Butaleja", "Dokolo", "Gulu", "Hoima", "Ibanda",
    "Jinja", "Kabarole", "Kabale", "Kampala", "Kamuli",
    "Kasese", "Kiboga", "Kisoro", "Kitgum", "Kumi"
};
			
		return ugandaStates;	
			
		}else if(country=="rwanda"){
			String[] rwandaStates = {
    "Eastern Province",
    "Kigali City",
    "Northern Province",
    "Southern Province",
    "Western Province"
};
		return rwandaStates;	
			
		}else if(country=="burundi"){
			
			String[] burundiStates = {
    "Bubanza", "Bujumbura Mairie", "Bujumbura Rural",
    "Bururi", "Cankuzo", "Cibitoke", "Gitega",
    "Karuzi", "Kayanza", "Kirundo", "Makamba",
    "Muramvya", "Muyinga", "Mwaro", "Ngozi",
    "Rutana", "Ruyigi"
};

        return burundiStates;
		
		
		}else if(country=="zambia"){
			
			String[] zambiaStates = {
    "Central", "Copperbelt", "Eastern", "Luapula",
    "Lusaka", "Muchinga", "Northern", "North-Western",
    "Southern", "Western"
};

        return zambiaStates;
		
		
		}else if(country=="zimbabwe"){
			String[] zimbabweStates = {
    "Bulawayo", "Harare", "Manicaland", "Mashonaland Central",
    "Mashonaland East", "Mashonaland West", "Masvingo",
    "Matabeleland North", "Matabeleland South", "Midlands"
};
			return zimbabweStates;
			
			
		
		}else if(country=="botswana"){
			String[] botswanaStates = {
    "Central District", "Ghanzi District", "Kgalagadi District",
    "Kgatleng District", "Kweneng District", "North-East District",
    "North-West District", "South-East District", "Southern District"
};
		return botswanaStates;	
			
			
		}else if(country=="namibia"){
			String[] namibiaStates = {
    "Erongo", "Hardap", "Karas", "Kavango East", "Kavango West",
    "Khomas", "Kunene", "Ohangwena", "Omaheke", "Omusati",
    "Oshana", "Oshikoto", "Otjozondjupa", "Zambezi"
};
			
		return namibiaStates;	
			
		}else if(country=="mozambique"){
			String[] mozambiqueStates = {
    "Cabo Delgado", "Gaza", "Inhambane", "Manica",
    "Maputo", "Maputo City", "Nampula", "Niassa",
    "Sofala", "Tete", "Zambezia"
};
			
			
		return mozambiqueStates;	
			
		}else if(country=="madagascar"){
			
			String[] madagascarStates = {
    "Analamanga", "Bongolava", "Diana", "Haute Matsiatra",
    "Ihorombe", "Itasy", "Melaky", "Menabe",
    "Sava", "Sofia", "Vakinankaratra", "Vatovavy-Fitovinany",
    "Atsimo-Andrefana", "Atsimo-Atsinanana", "Alaotra-Mangoro",
    "Amoron'i Mania", "Analanjirofo", "Androy"
};
		return madagascarStates;	
			
		}else if(country=="mauritius"){
			
			String[] mauritiusStates = {
    "Black River", "Flacq", "Grand Port",
    "Moka", "Pamplemousses", "Plaines Wilhems",
    "Port Louis", "Riviere du Rempart",
    "Savanne"
};
		return mauritiusStates;
		
		}else if(country=="seychelle"){
			String[] seychellesStates = {
    "Anse Boileau", "Anse Royale", "Au Cap",
    "Baie Lazare", "Beau Vallon", "Bel Ombre",
    "Cascade", "Glacis", "Grand Anse Mahe",
    "La Digue", "Mont Fleuri", "Pointe La Rue",
    "Port Glaud", "Praslin"
};
			
		return seychellesStates;	
			
		}else if(country=="ghana"){
			
			String[] ghanaStates = {
    "Ahafo", "Ashanti", "Bono", "Bono East",
    "Central", "Eastern", "Greater Accra",
    "North East", "Northern", "Oti",
    "Savannah", "Upper East", "Upper West",
    "Volta", "Western", "Western North"
};
			
		return ghanaStates;
		
		}else if(country=="senegal"){
			String[] senegalStates = {
    "Dakar", "Diourbel", "Fatick", "Kaffrine",
    "Kaolack", "Kédougou", "Kolda", "Louga",
    "Matam", "Saint-Louis", "Sédhiou",
    "Tambacounda", "Thiès", "Ziguinchor"
};
			
		return senegalStates;	
			
			
			
		}else if(country=="mali"){
			String[] maliStates = {
    "Bamako", "Gao", "Kayes", "Kidal",
    "Koulikoro", "Ménaka", "Mopti",
    "Ségou", "Sikasso", "Taoudénit",
    "Tombouctou"
};
			
		return maliStates;	
			
			
		}else if(country=="burkina Faso"){
			
			String[] burkinaFasoStates = {
    "Boucle du Mouhoun", "Cascades", "Centre",
    "Centre-Est", "Centre-Nord", "Centre-Ouest",
    "Centre-Sud", "Est", "Hauts-Bassins",
    "Nord", "Plateau-Central", "Sahel",
    "Sud-Ouest"
};
		return burkinaFasoStates;
		
		}else if(country=="niger"){
			
			String[] nigerStates = {
    "Agadez", "Diffa", "Dosso", "Maradi",
    "Niamey", "Tahoua", "Tillaberi", "Zinder"
};
		return nigerStates;	
			
		}else if(country=="chad"){
			String[] chadStates = {
    "Bahr el Gazel", "Batha", "Borkou", "Chari-Baguirmi",
    "Ennedi East", "Ennedi West", "Guera", "Hadjer-Lamis",
    "Kanem", "Lac", "Logone Occidental", "Logone Oriental",
    "Mandoul", "Mayo-Kebbi East", "Mayo-Kebbi West",
    "Moyen-Chari", "N'Djamena", "Ouaddai",
    "Salamat", "Sila", "Tandjile", "Tibesti",
    "Wadi Fira"
};
			
		return 	chadStates;
			
	
		}else if(country=="cameroon"){
			String[] cameroonStates = {
    "Adamawa", "Centre", "East", "Far North",
    "Littoral", "North", "Northwest", "South",
    "Southwest", "West"
};
			
			
		return cameroonStates;	
			
		}else if(country=="central African Republic"){
			
			String[] centralAfricanRepublicStates = {
    "Bamingui-Bangoran", "Bangui", "Basse-Kotto",
    "Haute-Kotto", "Haut-Mbomou", "Kemo",
    "Lobaye", "Mambere-Kadei", "Mbomou",
    "Nana-Grebizi", "Nana-Mambere", "Ouham",
    "Ouham-Pende", "Sangha-Mbaere", "Vakaga"
};
			
		return centralAfricanRepublicStates;	
			
		}else if(country=="democratic Republic Of Congo"){
			String[] democraticRepublicOfCongoStates = {
    "Bas-Uele", "Equateur", "Haut-Katanga", "Haut-Lomami",
    "Haut-Uele", "Ituri", "Kasai", "Kasai Central",
    "Kasai Oriental", "Kinshasa", "Kongo Central",
    "Kwango", "Kwilu", "Lomami", "Lualaba",
    "Mai-Ndombe", "Maniema", "Mongala",
    "Nord-Kivu", "Nord-Ubangi", "Sankuru",
    "Sud-Kivu", "Sud-Ubangi", "Tanganyika",
    "Tshuapa"
};
			
			
		return democraticRepublicOfCongoStates;	
			
			
		}else if(country=="republic Of Congo"){
			String[] republicOfCongoStates = {
    "Bouenza", "Brazzaville", "Cuvette",
    "Cuvette-Ouest", "Kouilou", "Lekoumou",
    "Likouala", "Niari", "Plateaux",
    "Pool", "Pointe-Noire", "Sangha"
};
			
			
			
		return republicOfCongoStates;
		
		}else if(country=="gabon"){
			String[] gabonStates = {
    "Estuaire", "Haut-Ogooue", "Moyen-Ogooue",
    "Ngounie", "Nyanga", "Ogooue-Ivindo",
    "Ogooue-Lolo", "Ogooue-Maritime",
    "Woleu-Ntem"
};
			
			
		return gabonStates;
		
		}else if(country=="angola"){
			String[] angolaStates = {
    "Bengo", "Benguela", "Bie", "Cabinda",
    "Cuando Cubango", "Cuanza Norte", "Cuanza Sul",
    "Cunene", "Huambo", "Huila",
    "Luanda", "Lunda Norte", "Lunda Sul",
    "Malanje", "Moxico", "Namibe",
    "Uige", "Zaire"
};
			
			
		return angolaStates;	
			
		}else if(country=="sao Tome And Principe"){
			String[] saoTomeAndPrincipeStates = {
    "Agua Grande", "Cantagalo", "Caué",
    "Lemba", "Lobata", "Mé-Zóchi",
    "Príncipe"
};
			
			
		return saoTomeAndPrincipeStates;	
			
			
			
		}else if(country=="capeVerde"){
			
			String[] capeVerdeStates = {
    "Boa Vista", "Brava", "Fogo",
    "Maio", "Mosteiros", "Paul",
    "Porto Novo", "Praia", "Ribeira Brava",
    "Ribeira Grande", "Sal", "Santa Catarina",
    "Santa Cruz", "São Domingos", "São Filipe",
    "São Miguel", "São Nicolau", "São Salvador do Mundo",
    "São Vicente", "Tarrafal"
};
			
			
		return capeVerdeStates;
		
		}else if(country=="equatorial Guinea"){
			String[] equatorialGuineaStates = {
    "Annobon", "Bioko Norte", "Bioko Sur",
    "Centro Sur", "Djibloho", "Kie-Ntem",
    "Litoral", "Wele-Nzas"
};
			
			
		return equatorialGuineaStates;	
			
		}else if(country=="guinea"){
			String[] guineaStates = {
    "Boke", "Conakry", "Faranah",
    "Kankan", "Kindia", "Labe",
    "Mamou", "Nzerekore"
};
			
		return guineaStates;	
			
			
			
		}else if(country==" guinea Bissau"){
			String[] guineaBissauStates = {
    "Bafata", "Biombo", "Bissau",
    "Bolama", "Cacheu", "Gabu",
    "Oio", "Quinara", "Tombali"
};
			
			
		return  guineaBissauStates;	
			
			
		}else if(country=="sierra Leone"){
			String[] sierraLeoneStates = {
    "Eastern Province", "North West Province",
    "Northern Province", "Southern Province",
    "Western Area"
};
			
		return sierraLeoneStates;	
			
			
			
		}else if(country=="liberia"){
			
			String[] liberiaStates = {
    "Bomi", "Bong", "Gbarpolu",
    "Grand Bassa", "Grand Cape Mount",
    "Grand Gedeh", "Grand Kru",
    "Lofa", "Margibi", "Maryland",
    "Montserrado", "Nimba",
    "River Cess", "River Gee",
    "Sinoe"
};
			
		return liberiaStates;
		
		}else if(country=="cote DIvoire"){
			String[] coteDIvoireStates = {
    "Abidjan", "Bas-Sassandra", "Comoe",
    "Denguele", "Goh-Djiboua", "Lacs",
    "Lagunes", "Montagnes", "Sassandra-Marahoue",
    "Savanes", "Vallee du Bandama",
    "Woroba", "Yamoussoukro", "Zanzan"
};
			
			
			
		return coteDIvoireStates;	
			
			
		}else if(country=="togo"){
			String[] togoStates = {
    "Centrale", "Kara",
    "Maritime", "Plateaux",
    "Savanes"
};
			
		return togoStates;	
			
			
		}else if(country==" benin"){
			String[] beninStates = {
    "Alibori", "Atacora", "Atlantique",
    "Borgou", "Collines", "Couffo",
    "Donga", "Littoral", "Mono",
    "Oueme", "Plateau", "Zou"
};
			
			
		return  beninStates;	
			
			
		}else if(country=="gambia"){
			String[] gambiaStates = {
    "Banjul", "Central River",
    "Lower River", "North Bank",
    "Upper River", "West Coast"
};
			
			
			
		return gambiaStates;	
			
		}else if(country=="mauritania"){
			String[] mauritaniaStates = {
    "Adrar", "Assaba", "Brakna",
    "Dakhlet Nouadhibou", "Gorgol",
    "Guidimaka", "Hodh Ech Chargui",
    "Hodh El Gharbi", "Inchiri",
    "Nouakchott-Nord", "Nouakchott-Ouest",
    "Nouakchott-Sud", "Tagant",
    "Tiris Zemmour", "Trarza"
};
			
			
		return mauritaniaStates;	
			
		}else if(country=="eritrea"){
			String[] eritreaStates = {
    "Anseba", "Central", "Gash-Barka",
    "Northern Red Sea", "Southern",
    "Southern Red Sea"
};
			
		return eritreaStates;	
			
		}else if(country=="djibouti"){
			String[] djiboutiStates = {
    "Ali Sabieh", "Arta", "Dikhil",
    "Djibouti", "Obock", "Tadjourah"
};
			
			
		return djiboutiStates;	
			
		}else if(country=="somalia"){
			String[] somaliaStates = {
    "Awdal", "Bakool", "Banaadir", "Bari", "Bay",
    "Galguduud", "Gedo", "Hiran", "Lower Juba", "Lower Shabelle",
    "Middle Juba", "Middle Shabelle", "Mudug", "Nugal",
    "Sanaag", "Sool", "Togdheer", "Woqooyi Galbeed"
};
			
			
			
		return somaliaStates;	
			
		}else if(country=="eswatini"){
			String[] eswatiniStates = {
    "Hhohho", "Lubombo",
    "Manzini", "Shiselweni"
};
		return eswatiniStates;	
			
			
		}else if(country=="lesotho"){
			String[] lesothoStates = {
    "Berea", "Butha-Buthe", "Leribe",
    "Mafeteng", "Maseru", "Mohale's Hoek",
    "Mokhotlong", "Qacha's Nek",
    "Quthing", "Thaba-Tseka"
};
			
		return lesothoStates;	
			
			
			
		}else if(country=="malawi"){
			String[] malawiStates = {
    "Balaka", "Blantyre", "Chikwawa", "Chiradzulu", "Chitipa",
    "Dedza", "Dowa", "Karonga", "Kasungu", "Lilongwe",
    "Machinga", "Mangochi", "Mchinji", "Mulanje", "Mwanza",
    "Mzimba", "Neno", "Nkhata Bay", "Nkhotakota", "Nsanje",
    "Ntcheu", "Ntchisi", "Phalombe", "Rumphi", "Salima",
    "Thyolo", "Zomba"
};
			
			
		return malawiStates;	
			
		}else if(country=="comoros"){
			String[] comorosStates = {
    "Anjouan",
    "Grande Comore",
    "Moheli"
};
			
			
			
			
		return comorosStates;	
			
		}else if(country=="southSudan"){
			String[] southSudanStates = {
    "Central Equatoria", "Eastern Equatoria", "Jonglei",
    "Lakes", "Northern Bahr el Ghazal", "Unity",
    "Upper Nile", "Warrap", "Western Bahr el Ghazal",
    "Western Equatoria"
};
			
			
		return southSudanStates;	
			
		}else if(country=="greece"){
			String[] greeceStates = {
    "Attica", "Central Greece", "Central Macedonia", "Crete",
    "East Macedonia and Thrace", "Epirus", "Ionian Islands",
    "North Aegean", "Peloponnese", "South Aegean",
    "Thessaly", "West Greece", "West Macedonia"
};
			
			
			
		return greeceStates;	
			
		}else if(country=="albania"){
			String[] albaniaStates = {
    "Berat", "Diber", "Durres", "Elbasan",
    "Fier", "Gjirokaster", "Korce",
    "Kukes", "Lezhe", "Shkoder",
    "Tirana", "Vlore"
};
			
		return albaniaStates;	
				}else if(country=="north macedonia"){
			String[] northMacedoniaStates = {
				"Skopje", "Pelagonia", "Polog", "Eastern",
				"Northeastern", "Southeastern", "Southwestern",
				"Vardar"
			};

			return northMacedoniaStates;

		}else if(country=="kosovo"){
			String[] kosovoStates = {
				"Ferizaj", "Gjakova", "Gjilan",
				"Mitrovica", "Peja", "Pristina",
				"Prizren"
			};

			return kosovoStates;

		}else if(country=="montenegro"){
			String[] montenegroStates = {
				"Andrijevica", "Bar", "Berane", "Bijelo Polje",
				"Budva", "Cetinje", "Danilovgrad", "Herceg Novi",
				"Kolasin", "Kotor", "Mojkovac", "Niksic",
				"Plav", "Pljevlja", "Pluzine", "Podgorica",
				"Rozaje", "Savnik", "Tivat", "Ulcinj",
				"Zabljak"
			};

			return montenegroStates;

		}else if(country=="serbia"){
			String[] serbiaStates = {
				"Belgrade", "Backa", "Banat", "Bor",
				"Branicevo", "Jablanica", "Kolubara",
				"Macva", "Moravica", "Nisava",
				"Pcinja", "Pirot", "Podunavlje",
				"Pomoravlje", "Rasina", "Raska",
				"South Backa", "South Banat",
				"Srem", "Sumadija", "Toplica",
				"Zajecar", "Zlatibor"
			};

			return serbiaStates;

		}else if(country=="bosnia and herzegovina"){
			String[] bosniaAndHerzegovinaStates = {
				"Federation of Bosnia and Herzegovina",
				"Republika Srpska",
				"Brcko District"
			};

			return bosniaAndHerzegovinaStates;

		}else if(country=="croatia"){
			String[] croatiaStates = {
				"Bjelovar-Bilogora", "Brod-Posavina", "Dubrovnik-Neretva",
				"Istria", "Karlovac", "Koprivnica-Krizevci",
				"Krapina-Zagorje", "Lika-Senj", "Medimurje",
				"Osijek-Baranja", "Pozega-Slavonia",
				"Primorje-Gorski Kotar", "Sisak-Moslavina",
				"Split-Dalmatia", "Sibenik-Knin",
				"Varazdin", "Virovitica-Podravina",
				"Vukovar-Srijem", "Zadar",
				"Zagreb County", "City of Zagreb"
			};

			return croatiaStates;

		}else if(country=="slovenia"){
			String[] sloveniaStates = {
				"Central Slovenia", "Drava", "Gorizia",
				"Carinthia", "Coastal-Karst", "Lower Sava",
				"Mura", "Sava", "Savinja",
				"Southeast Slovenia", "Upper Carniola",
				"Inner Carniola-Karst"
			};

			return sloveniaStates;

		}else if(country=="hungary"){
			String[] hungaryStates = {
				"Bacs-Kiskun", "Baranya", "Bekes", "Borsod-Abauj-Zemplen",
				"Budapest", "Csongrad-Csanad", "Fejer", "Gyor-Moson-Sopron",
				"Hajdu-Bihar", "Heves", "Jasz-Nagykun-Szolnok",
				"Komarom-Esztergom", "Nograd", "Pest",
				"Somogy", "Szabolcs-Szatmar-Bereg",
				"Tolna", "Vas", "Veszprem", "Zala"
			};

			return hungaryStates;

		}else if(country=="romania"){
			String[] romaniaStates = {
				"Alba", "Arad", "Arges", "Bacau", "Bihor",
				"Bistrita-Nasaud", "Botosani", "Braila", "Brasov",
				"Bucharest", "Buzau", "Calarasi", "Caras-Severin",
				"Cluj", "Constanta", "Covasna", "Dambovita",
				"Dolj", "Galati", "Giurgiu", "Gorj",
				"Harghita", "Hunedoara", "Ialomita", "Iasi",
				"Ilfov", "Maramures", "Mehedinti", "Mures",
				"Neamt", "Olt", "Prahova", "Salaj",
				"Satu Mare", "Sibiu", "Suceava", "Teleorman",
				"Timis", "Tulcea", "Valcea", "Vaslui", "Vrancea"
			};

			return romaniaStates;

		}else if(country=="bulgaria"){
			String[] bulgariaStates = {
				"Blagoevgrad", "Burgas", "Dobrich", "Gabrovo",
				"Haskovo", "Kardzhali", "Kyustendil", "Lovech",
				"Montana", "Pazardzhik", "Pernik", "Pleven",
				"Plovdiv", "Razgrad", "Ruse", "Shumen",
				"Silistra", "Sliven", "Smolyan", "Sofia",
				"Sofia Province", "Stara Zagora", "Targovishte",
				"Varna", "Veliko Tarnovo", "Vidin", "Vratsa", "Yambol"
			};

			return bulgariaStates;
				}else if(country=="moldova"){
			String[] moldovaStates = {
				"Anenii Noi", "Balti", "Basarabeasca", "Bender",
				"Briceni", "Cahul", "Calarasi", "Cantemir",
				"Causeni", "Chisinau", "Cimislia", "Criuleni",
				"Donduseni", "Drochia", "Dubasari", "Edinet",
				"Falesti", "Floresti", "Gagauzia", "Glodeni",
				"Hincesti", "Ialoveni", "Leova", "Nisporeni",
				"Ocnita", "Orhei", "Rezina", "Riscani",
				"Singerei", "Soldanesti", "Soroca", "Stefan Voda",
				"Straseni", "Taraclia", "Telenesti", "Ungheni"
			};

			return moldovaStates;

		}else if(country=="ukraine"){
			String[] ukraineStates = {
				"Cherkasy", "Chernihiv", "Chernivtsi", "Dnipropetrovsk",
				"Donetsk", "Ivano-Frankivsk", "Kharkiv", "Kherson",
				"Khmelnytskyi", "Kirovohrad", "Kyiv", "Kyiv City",
				"Luhansk", "Lviv", "Mykolaiv", "Odesa",
				"Poltava", "Rivne", "Sumy", "Ternopil",
				"Vinnytsia", "Volyn", "Zakarpattia",
				"Zaporizhzhia", "Zhytomyr"
			};

			return ukraineStates;

		}else if(country=="belarus"){
			String[] belarusStates = {
				"Brest", "Gomel", "Grodno",
				"Minsk", "Minsk City",
				"Mogilev", "Vitebsk"
			};

			return belarusStates;

		}else if(country=="poland"){
			String[] polandStates = {
				"Greater Poland", "Kuyavian-Pomeranian", "Lesser Poland",
				"Lodz", "Lower Silesian", "Lublin",
				"Lubusz", "Masovian", "Opole",
				"Podkarpackie", "Podlaskie", "Pomeranian",
				"Silesian", "Subcarpathian", "Swietokrzyskie",
				"Warmian-Masurian", "West Pomeranian"
			};

			return polandStates;

		}else if(country=="czech republic"){
			String[] czechRepublicStates = {
				"Central Bohemian", "Hradec Kralove", "Karlovy Vary",
				"Liberec", "Moravian-Silesian", "Olomouc",
				"Pardubice", "Pilsen", "Prague",
				"South Bohemian", "South Moravian",
				"Usti nad Labem", "Vysocina", "Zlin"
			};

			return czechRepublicStates;

		}else if(country=="slovakia"){
			String[] slovakiaStates = {
				"Banska Bystrica", "Bratislava", "Kosice",
				"Nitra", "Presov", "Trencin",
				"Trnava", "Zilina"
			};

			return slovakiaStates;

		}else if(country=="austria"){
			String[] austriaStates = {
				"Burgenland", "Carinthia", "Lower Austria",
				"Upper Austria", "Salzburg", "Styria",
				"Tyrol", "Vorarlberg", "Vienna"
			};

			return austriaStates;

		}else if(country=="switzerland"){
			String[] switzerlandStates = {
				"Aargau", "Appenzell Ausserrhoden", "Appenzell Innerrhoden",
				"Basel-Landschaft", "Basel-Stadt", "Bern",
				"Fribourg", "Geneva", "Glarus",
				"Graubunden", "Jura", "Lucerne",
				"Neuchatel", "Nidwalden", "Obwalden",
				"Schaffhausen", "Schwyz", "Solothurn",
				"St. Gallen", "Thurgau", "Ticino",
				"Uri", "Valais", "Vaud",
				"Zug", "Zurich"
			};

			return switzerlandStates;

		}else if(country=="belgium"){
			String[] belgiumStates = {
				"Antwerp", "Brussels", "East Flanders",
				"Flemish Brabant", "Hainaut", "Liege",
				"Limburg", "Luxembourg", "Namur",
				"Walloon Brabant", "West Flanders"
			};

			return belgiumStates;

		}else if(country=="netherlands"){
			String[] netherlandsStates = {
				"Drenthe", "Flevoland", "Friesland",
				"Gelderland", "Groningen", "Limburg",
				"North Brabant", "North Holland", "Overijssel",
				"South Holland", "Utrecht", "Zeeland"
			};

			return netherlandsStates;
				}else if(country=="luxembourg"){
			String[] luxembourgStates = {
				"Capellen", "Clervaux", "Diekirch",
				"Echternach", "Esch-sur-Alzette", "Grevenmacher",
				"Luxembourg", "Mersch", "Redange",
				"Remich", "Vianden", "Wiltz"
			};

			return luxembourgStates;

		}else if(country=="ireland"){
			String[] irelandStates = {
				"Carlow", "Cavan", "Clare", "Cork",
				"Donegal", "Dublin", "Galway", "Kerry",
				"Kildare", "Kilkenny", "Laois", "Leitrim",
				"Limerick", "Longford", "Louth", "Mayo",
				"Meath", "Monaghan", "Offaly", "Roscommon",
				"Sligo", "Tipperary", "Waterford",
				"Westmeath", "Wexford", "Wicklow"
			};

			return irelandStates;

		}else if(country=="portugal"){
			String[] portugalStates = {
				"Aveiro", "Beja", "Braga", "Braganca",
				"Castelo Branco", "Coimbra", "Evora", "Faro",
				"Guarda", "Leiria", "Lisbon", "Portalegre",
				"Porto", "Santarem", "Setubal", "Viana do Castelo",
				"Vila Real", "Viseu", "Azores", "Madeira"
			};

			return portugalStates;

		}else if(country=="norway"){
			String[] norwayStates = {
				"Akershus", "Buskerud", "Finnmark", "Innlandet",
				"More og Romsdal", "Nordland", "Oslo",
				"Rogaland", "Telemark", "Troms",
				"Trondelag", "Vestfold", "Vestland", "Ostfold"
			};

			return norwayStates;

		}else if(country=="sweden"){
			String[] swedenStates = {
				"Blekinge", "Dalarna", "Gavleborg", "Gotland",
				"Halland", "Jamtland", "Jonkoping", "Kalmar",
				"Kronoberg", "Norrbotten", "Orebro", "Ostergotland",
				"Skane", "Sodermanland", "Stockholm",
				"Uppsala", "Varmland", "Vasterbotten",
				"Vasternorrland", "Vastmanland",
				"Vastra Gotaland"
			};

			return swedenStates;

		}else if(country=="finland"){
			String[] finlandStates = {
				"Central Finland", "Central Ostrobothnia", "Kainuu",
				"Kanta-Hame", "Kymenlaakso", "Lapland",
				"North Karelia", "North Ostrobothnia",
				"North Savo", "Ostrobothnia", "Paijat-Hame",
				"Pirkanmaa", "Satakunta", "South Karelia",
				"South Ostrobothnia", "South Savo",
				"Uusimaa", "Varsinais-Suomi"
			};

			return finlandStates;

		}else if(country=="denmark"){
			String[] denmarkStates = {
				"Capital Region", "Central Denmark",
				"North Denmark", "Region Zealand",
				"Southern Denmark"
			};

			return denmarkStates;

		}else if(country=="iceland"){
			String[] icelandStates = {
				"Capital Region", "Eastern Region", "Northern Region",
				"Southern Peninsula", "Southern Region",
				"Western Region", "Westfjords"
			};

			return icelandStates;

		}else if(country=="estonia"){
			String[] estoniaStates = {
				"Harju", "Hiiu", "Ida-Viru", "Jogeva",
				"Jarva", "Laane", "Laane-Viru", "Parnu",
				"Polva", "Rapla", "Saare", "Tartu",
				"Valga", "Viljandi", "Voru"
			};

			return estoniaStates;

		}else if(country=="latvia"){
			String[] latviaStates = {
				"Augsdaugava", "Balvi", "Bauska", "Cesis",
				"Daugavpils", "Dobele", "Gulbene", "Jekabpils",
				"Jelgava", "Liepaja", "Limbazi", "Ludza",
				"Madona", "Ogre", "Preili", "Rezekne",
				"Riga", "Saldus", "Saulkrasti", "Sigulda",
				"Talsi", "Tukums", "Valka", "Valmiera", "Ventspils"
			};

			return latviaStates;
			
			
				}else if(country=="lithuania"){
			String[] lithuaniaStates = {
				"Alytus", "Kaunas", "Klaipeda", "Marijampole",
				"Panevezys", "Siauliai", "Taurage",
				"Telsiai", "Utena", "Vilnius"
			};

			return lithuaniaStates;

		}else if(country=="andorra"){
			String[] andorraStates = {
				"Andorra la Vella", "Canillo", "Encamp",
				"Escaldes-Engordany", "La Massana",
				"Ordino", "Sant Julia de Loria"
			};

			return andorraStates;

		}else if(country=="monaco"){
			String[] monacoStates = {
				"La Condamine", "Monaco-Ville", "Monte Carlo"
			};

			return monacoStates;

		}else if(country=="liechtenstein"){
			String[] liechtensteinStates = {
				"Balzers", "Eschen", "Gamprin", "Mauren",
				"Planken", "Ruggell", "Schaan",
				"Schellenberg", "Triesen", "Triesenberg", "Vaduz"
			};

			return liechtensteinStates;

		}else if(country=="san marino"){
			String[] sanMarinoStates = {
				"Acquaviva", "Borgo Maggiore", "Chiesanuova",
				"Domagnano", "Faetano", "Fiorentino",
				"Montegiardino", "San Marino",
				"Serravalle"
			};

			return sanMarinoStates;

		}else if(country=="vatican city"){
			String[] vaticanCityStates = {
				"Vatican City"
			};

			return vaticanCityStates;

		}else if(country=="malta"){
			String[] maltaStates = {
				"Attard", "Birkirkara", "Birgu", "Cospicua",
				"Fgura", "Floriana", "Gzira", "Hamrun",
				"Marsa", "Mosta", "Msida", "Naxxar",
				"Paola", "Qormi", "Rabat", "San Gwann",
				"Sliema", "St. Julian's", "Valletta", "Zabbar"
			};

			return maltaStates;

		}else if(country=="cyprus"){
			String[] cyprusStates = {
				"Famagusta", "Kyrenia", "Larnaca",
				"Limassol", "Nicosia", "Paphos"
			};

			return cyprusStates;

		}else if(country=="armenia"){
			String[] armeniaStates = {
				"Aragatsotn", "Ararat", "Armavir",
				"Gegharkunik", "Kotayk", "Lori",
				"Shirak", "Syunik", "Tavush",
				"Vayots Dzor", "Yerevan"
			};

			return armeniaStates;

		}else if(country=="azerbaijan"){
			String[] azerbaijanStates = {
				"Absheron", "Baku", "Ganja",
				"Lankaran", "Mingachevir", "Nakhchivan",
				"Shaki", "Shirvan", "Sumqayit",
				"Yevlakh"
			};

			return azerbaijanStates;
		
		
				}else if(country=="georgia"){
			String[] georgiaStates = {
				"Adjara", "Guria", "Imereti", "Kakheti",
				"Kvemo Kartli", "Mtskheta-Mtianeti",
				"Racha-Lechkhumi and Kvemo Svaneti",
				"Samegrelo-Zemo Svaneti", "Samtskhe-Javakheti",
				"Shida Kartli", "Tbilisi"
			};

			return georgiaStates;

		}else if(country=="kazakhstan"){
			String[] kazakhstanStates = {
				"Abai", "Akmola", "Aktobe", "Almaty",
				"Atyrau", "East Kazakhstan", "Jetisu",
				"Karaganda", "Kostanay", "Kyzylorda",
				"Mangystau", "North Kazakhstan", "Pavlodar",
				"Turkistan", "Ulytau", "West Kazakhstan",
				"Zhambyl", "Zhetisu", "Astana",
				"Almaty City", "Shymkent"
			};

			return kazakhstanStates;

		}else if(country=="uzbekistan"){
			String[] uzbekistanStates = {
				"Andijan", "Bukhara", "Fergana",
				"Jizzakh", "Karakalpakstan", "Khorezm",
				"Namangan", "Navoiy", "Qashqadaryo",
				"Samarkand", "Sirdaryo", "Surxondaryo",
				"Tashkent", "Tashkent City"
			};

			return uzbekistanStates;

		}else if(country=="turkmenistan"){
			String[] turkmenistanStates = {
				"Ahal", "Balkan", "Dashoguz",
				"Lebap", "Mary", "Ashgabat"
			};

			return turkmenistanStates;

		}else if(country=="kyrgyzstan"){
			String[] kyrgyzstanStates = {
				"Batken", "Bishkek", "Chuy",
				"Issyk-Kul", "Jalal-Abad", "Naryn",
				"Osh", "Osh City", "Talas"
			};

			return kyrgyzstanStates;

		}else if(country=="tajikistan"){
			String[] tajikistanStates = {
				"Dushanbe", "Gorno-Badakhshan",
				"Khatlon", "Sughd",
				"Districts of Republican Subordination"
			};

			return tajikistanStates;

		}else if(country=="north korea"){
			String[] northKoreaStates = {
				"Chagang", "North Hamgyong", "South Hamgyong",
				"North Hwanghae", "South Hwanghae",
				"Kangwon", "North Pyongan", "South Pyongan",
				"Ryanggang", "Pyongyang",
				"Nampo", "Rason"
			};

			return northKoreaStates;

		}else if(country=="taiwan"){
			String[] taiwanStates = {
				"Changhua", "Chiayi", "Hsinchu",
				"Hualien", "Kaohsiung", "Keelung",
				"Miaoli", "Nantou", "New Taipei",
				"Pingtung", "Taichung", "Tainan",
				"Taipei", "Taitung", "Taoyuan",
				"Yilan", "Yunlin"
			};

			return taiwanStates;

		}else if(country=="timor-leste"){
			String[] timorLesteStates = {
				"Aileu", "Ainaro", "Baucau",
				"Bobonaro", "Cova Lima", "Dili",
				"Ermera", "Lautem", "Liquica",
				"Manatuto", "Manufahi", "Oecusse",
				"Viqueque"
			};

			return timorLesteStates;

		}else if(country=="papua new guinea"){
			String[] papuaNewGuineaStates = {
				"Central", "Chimbu", "East New Britain",
				"East Sepik", "Eastern Highlands",
				"Enga", "Gulf", "Hela",
				"Jiwaka", "Madang",
				"Manus", "Milne Bay",
				"Morobe", "National Capital District",
				"New Ireland", "Northern",
				"Southern Highlands", "West New Britain",
				"West Sepik", "Western",
				"Western Highlands"
			};

			return papuaNewGuineaStates;
		
				}else if(country=="new zealand"){
			String[] newZealandStates = {
				"Auckland", "Bay of Plenty", "Canterbury",
				"Gisborne", "Hawke's Bay", "Manawatu-Whanganui",
				"Marlborough", "Nelson", "Northland",
				"Otago", "Southland", "Taranaki",
				"Tasman", "Waikato", "Wellington",
				"West Coast"
			};

			return newZealandStates;

		}else if(country=="fiji"){
			String[] fijiStates = {
				"Central", "Eastern", "Northern",
				"Western", "Rotuma"
			};

			return fijiStates;

		}else if(country=="solomon islands"){
			String[] solomonIslandsStates = {
				"Central", "Choiseul", "Guadalcanal",
				"Honiara", "Isabel", "Makira-Ulawa",
				"Malaita", "Rennell and Bellona",
				"Temotu", "Western"
			};

			return solomonIslandsStates;

		}else if(country=="vanuatu"){
			String[] vanuatuStates = {
				"Malampa", "Penama", "Sanma",
				"Shefa", "Tafea", "Torba"
			};

			return vanuatuStates;

		}else if(country=="samoa"){
			String[] samoaStates = {
				"A'ana", "Aiga-i-le-Tai", "Atua",
				"Fa'asaleleaga", "Gaga'emauga", "Gagaifomauga",
				"Palauli", "Satupa'itea", "Tuamasaga",
				"Va'a-o-Fonoti", "Vaisigano"
			};

			return samoaStates;

		}else if(country=="tonga"){
			String[] tongaStates = {
				"'Eua", "Ha'apai", "Niuas",
				"Tongatapu", "Vava'u"
			};

			return tongaStates;

		}else if(country=="kiribati"){
			String[] kiribatiStates = {
				"Gilbert Islands", "Line Islands",
				"Phoenix Islands"
			};

			return kiribatiStates;

		}else if(country=="tuvalu"){
			String[] tuvaluStates = {
				"Funafuti", "Nanumanga", "Nanumea",
				"Niutao", "Nui", "Nukufetau",
				"Nukulaelae", "Vaitupu", "Niulakita"
			};

			return tuvaluStates;

		}else if(country=="nauru"){
			String[] nauruStates = {
				"Aiwo", "Anabar", "Anetan",
				"Anibare", "Baiti", "Boe",
				"Buada", "Denigomodu", "Ewa",
				"Ijuw", "Meneng", "Nibok",
				"Uaboe", "Yaren"
			};

			return nauruStates;

		}else if(country=="palau"){
			String[] palauStates = {
				"Aimeliik", "Airai", "Angaur",
				"Hatohobei", "Kayangel", "Koror",
				"Melekeok", "Ngaraard", "Ngarchelong",
				"Ngardmau", "Ngatpang", "Ngchesar",
				"Ngeremlengui", "Ngiwal", "Peleliu",
				"Sonsorol"
			};

			return palauStates;
		
				}else if(country=="marshall islands"){
			String[] marshallIslandsStates = {
				"Ailinginae", "Ailinglaplap", "Arno", "Aur",
				"Bikini", "Ebon", "Enewetak", "Jabat",
				"Jaluit", "Kili", "Kwajalein", "Lae",
				"Lib", "Likiep", "Majuro", "Maloelap",
				"Mejit", "Mili", "Namdrik", "Namu",
				"Rongelap", "Ujae", "Ujelang", "Utirik", "Wotho", "Wotje"
			};

			return marshallIslandsStates;

		}else if(country=="micronesia"){
			String[] micronesiaStates = {
				"Chuuk", "Kosrae", "Pohnpei", "Yap"
			};

			return micronesiaStates;

		}else if(country=="cook islands"){
			String[] cookIslandsStates = {
				"Aitutaki", "Atiu", "Manihiki", "Mangaia",
				"Mauke", "Mitiaro", "Palmerston", "Penrhyn",
				"Pukapuka", "Rakahanga", "Rarotonga"
			};

			return cookIslandsStates;

		}else if(country=="niue"){
			String[] niueStates = {
				"Alofi North", "Alofi South", "Avatele", "Hakupu",
				"Hikutavake", "Lakepa", "Liku", "Makefu",
				"Mutalau", "Namukulu", "Tamakautoga",
				"Toi", "Tuapa", "Vaiea"
			};

			return niueStates;

		}else if(country=="american samoa"){
			String[] americanSamoaStates = {
				"Eastern", "Manu'a", "Rose Island",
				"Swains Island", "Western"
			};

			return americanSamoaStates;

		}else if(country=="guam"){
			String[] guamStates = {
				"Agana Heights", "Asan-Maina", "Barrigada",
				"Chalan Pago-Ordot", "Dededo", "Hagatna",
				"Inarajan", "Mangilao", "Merizo",
				"Mongmong-Toto-Maite", "Piti", "Santa Rita",
				"Sinajana", "Tamuning", "Talofofo",
				"Umatac", "Yigo", "Yona"
			};

			return guamStates;

		}else if(country=="northern mariana islands"){
			String[] northernMarianaIslandsStates = {
				"Rota", "Saipan", "Tinian"
			};

			return northernMarianaIslandsStates;

		}else if(country=="greenland"){
			String[] greenlandStates = {
				"Avannaata", "Kujalleq", "Qeqertalik",
				"Qeqqata", "Sermersooq"
			};

			return greenlandStates;

		}else if(country=="faroe islands"){
			String[] faroeIslandsStates = {
				"Eysturoy", "Nordoyar", "Sandoy",
				"Streymoy", "Suduroy", "Vagar"
			};

			return faroeIslandsStates;

		}else if(country=="bermuda"){
			String[] bermudaStates = {
				"Devonshire", "Hamilton", "Paget",
				"Pembroke", "Saint George", "Sandys",
				"Smith's", "Southampton", "Warwick"
			};

			return bermudaStates;
		
				}else if(country=="bahamas"){
			String[] bahamasStates = {
				"Acklins", "Berry Islands", "Bimini",
				"Black Point", "Cat Island", "Central Abaco",
				"Central Andros", "Central Eleuthera", "Crooked Island",
				"East Grand Bahama", "Exuma", "Freeport",
				"Fresh Creek", "Harbour Island", "Hope Town",
				"Inagua", "Long Island", "Mangrove Cay",
				"Mayaguana", "Moore's Island", "New Providence",
				"North Abaco", "North Andros", "North Eleuthera",
				"Ragged Island", "Rum Cay", "San Salvador",
				"South Abaco", "South Andros", "South Eleuthera",
				"Spanish Wells", "West Grand Bahama"
			};

			return bahamasStates;

		}else if(country=="barbados"){
			String[] barbadosStates = {
				"Christ Church", "Saint Andrew", "Saint George",
				"Saint James", "Saint John", "Saint Joseph",
				"Saint Lucy", "Saint Michael", "Saint Peter",
				"Saint Philip", "Saint Thomas"
			};

			return barbadosStates;

		}else if(country=="jamaica"){
			String[] jamaicaStates = {
				"Clarendon", "Hanover", "Kingston",
				"Manchester", "Portland", "Saint Andrew",
				"Saint Ann", "Saint Catherine", "Saint Elizabeth",
				"Saint James", "Saint Mary", "Saint Thomas",
				"Trelawny", "Westmoreland"
			};

			return jamaicaStates;

		}else if(country=="haiti"){
			String[] haitiStates = {
				"Artibonite", "Centre", "Grand'Anse",
				"Nippes", "Nord", "Nord-Est",
				"Nord-Ouest", "Ouest", "Sud",
				"Sud-Est"
			};

			return haitiStates;

		}else if(country=="dominican republic"){
			String[] dominicanRepublicStates = {
				"Azua", "Baoruco", "Barahona", "Dajabon",
				"Duarte", "El Seibo", "Espaillat", "Hato Mayor",
				"Hermanas Mirabal", "Independencia", "La Altagracia",
				"La Romana", "La Vega", "Maria Trinidad Sanchez",
				"Monsenor Nouel", "Monte Cristi", "Monte Plata",
				"Pedernales", "Peravia", "Puerto Plata",
				"Samana", "San Cristobal", "San Jose de Ocoa",
				"San Juan", "San Pedro de Macoris",
				"Sanchez Ramirez", "Santiago",
				"Santiago Rodriguez", "Santo Domingo",
				"Valverde", "Distrito Nacional"
			};

			return dominicanRepublicStates;

		}else if(country=="cuba"){
			String[] cubaStates = {
				"Artemisa", "Camaguey", "Ciego de Avila",
				"Cienfuegos", "Granma", "Guantanamo",
				"Holguin", "Havana", "Las Tunas",
				"Matanzas", "Mayabeque", "Pinar del Rio",
				"Sancti Spiritus", "Santiago de Cuba",
				"Villa Clara", "Isla de la Juventud"
			};

			return cubaStates;

		}else if(country=="trinidad and tobago"){
			String[] trinidadAndTobagoStates = {
				"Arima", "Chaguanas", "Couva-Tabaquite-Talparo",
				"Diego Martin", "Mayaro-Rio Claro",
				"Penal-Debe", "Point Fortin",
				"Port of Spain", "Princes Town",
				"San Fernando", "San Juan-Laventille",
				"Sangre Grande", "Siparia",
				"Tobago", "Tunapuna-Piarco"
			};

			return trinidadAndTobagoStates;

		}else if(country=="belize"){
			String[] belizeStates = {
				"Belize", "Cayo", "Corozal",
				"Orange Walk", "Stann Creek", "Toledo"
			};

			return belizeStates;

		}else if(country=="guatemala"){
			String[] guatemalaStates = {
				"Alta Verapaz", "Baja Verapaz", "Chimaltenango",
				"Chiquimula", "El Progreso", "Escuintla",
				"Guatemala", "Huehuetenango", "Izabal",
				"Jalapa", "Jutiapa", "Peten",
				"Quetzaltenango", "Quiche", "Retalhuleu",
				"Sacatepequez", "San Marcos", "Santa Rosa",
				"Solola", "Suchitepequez", "Totonicapan",
				"Zacapa"
			};

			return guatemalaStates;

		}else if(country=="honduras"){
			String[] hondurasStates = {
				"Atlantida", "Choluteca", "Colon",
				"Comayagua", "Copan", "Cortes",
				"El Paraiso", "Francisco Morazan",
				"Gracias a Dios", "Intibuca",
				"Islas de la Bahia", "La Paz",
				"Lempira", "Ocotepeque", "Olancho",
				"Santa Barbara", "Valle", "Yoro"
			};

			return hondurasStates;
		
				}else if(country=="el salvador"){
			String[] elSalvadorStates = {
				"Ahuachapan", "Cabanas", "Chalatenango",
				"Cuscatlan", "La Libertad", "La Paz",
				"La Union", "Morazan", "San Miguel",
				"San Salvador", "San Vicente",
				"Santa Ana", "Sonsonate", "Usulutan"
			};

			return elSalvadorStates;

		}else if(country=="nicaragua"){
			String[] nicaraguaStates = {
				"Boaco", "Carazo", "Chinandega",
				"Chontales", "Esteli", "Granada",
				"Jinotega", "Leon", "Madriz",
				"Managua", "Masaya", "Matagalpa",
				"North Caribbean Coast", "Nueva Segovia",
				"Rio San Juan", "Rivas",
				"South Caribbean Coast"
			};

			return nicaraguaStates;

		}else if(country=="costa rica"){
			String[] costaRicaStates = {
				"Alajuela", "Cartago", "Guanacaste",
				"Heredia", "Limon", "Puntarenas",
				"San Jose"
			};

			return costaRicaStates;

		}else if(country=="panama"){
			String[] panamaStates = {
				"Bocas del Toro", "Chiriqui", "Cocle",
				"Colon", "Darien", "Embera",
				"Herrera", "Los Santos", "Ngabe-Bugle",
				"Panama", "Panama Oeste", "Veraguas"
			};

			return panamaStates;

		}else if(country=="suriname"){
			String[] surinameStates = {
				"Brokopondo", "Commewijne", "Coronie",
				"Marowijne", "Nickerie", "Para",
				"Paramaribo", "Saramacca",
				"Sipaliwini", "Wanica"
			};

			return surinameStates;

		}else if(country=="guyana"){
			String[] guyanaStates = {
				"Barima-Waini", "Cuyuni-Mazaruni",
				"Demerara-Mahaica", "East Berbice-Corentyne",
				"Essequibo Islands-West Demerara",
				"Mahaica-Berbice", "Pomeroon-Supenaam",
				"Potaro-Siparuni", "Upper Demerara-Berbice",
				"Upper Takutu-Upper Essequibo"
			};

			return guyanaStates;

		}else if(country=="paraguay"){
			String[] paraguayStates = {
				"Alto Paraguay", "Alto Parana", "Amambay",
				"Asuncion", "Boqueron", "Caaguazu",
				"Caazapa", "Canindeyu", "Central",
				"Concepcion", "Cordillera", "Guaira",
				"Itapua", "Misiones", "Neembucu",
				"Paraguari", "Presidente Hayes",
				"San Pedro"
			};

			return paraguayStates;

		}else if(country=="uruguay"){
			String[] uruguayStates = {
				"Artigas", "Canelones", "Cerro Largo",
				"Colonia", "Durazno", "Flores",
				"Florida", "Lavalleja", "Maldonado",
				"Montevideo", "Paysandu", "Rio Negro",
				"Rivera", "Rocha", "Salto",
				"San Jose", "Soriano", "Tacuarembo",
				"Treinta y Tres"
			};

			return uruguayStates;

		}else if(country=="venezuela"){
			String[] venezuelaStates = {
				"Amazonas", "Anzoategui", "Apure",
				"Aragua", "Barinas", "Bolivar",
				"Carabobo", "Cojedes", "Delta Amacuro",
				"Falcon", "Guarico", "Lara",
				"Merida", "Miranda", "Monagas",
				"Nueva Esparta", "Portuguesa", "Sucre",
				"Tachira", "Trujillo", "Vargas",
				"Yaracuy", "Zulia", "Caracas"
			};

			return venezuelaStates;

		}else if(country=="ecuador"){
			String[] ecuadorStates = {
				"Azuay", "Bolivar", "Canar",
				"Carchi", "Chimborazo", "Cotopaxi",
				"El Oro", "Esmeraldas", "Galapagos",
				"Guayas", "Imbabura", "Loja",
				"Los Rios", "Manabi", "Morona-Santiago",
				"Napo", "Orellana", "Pastaza",
				"Pichincha", "Santa Elena", "Santo Domingo de los Tsachilas",
				"Sucumbios", "Tungurahua", "Zamora-Chinchipe"
			};

			return ecuadorStates;
				}else if(country=="peru"){
			String[] peruStates = {
				"Amazonas", "Ancash", "Apurimac",
				"Arequipa", "Ayacucho", "Cajamarca",
				"Callao", "Cusco", "Huancavelica",
				"Huanuco", "Ica", "Junin",
				"La Libertad", "Lambayeque", "Lima",
				"Loreto", "Madre de Dios", "Moquegua",
				"Pasco", "Piura", "Puno",
				"San Martin", "Tacna", "Tumbes",
				"Ucayali"
			};

			return peruStates;

		}else if(country=="bolivia"){
			String[] boliviaStates = {
				"Beni", "Chuquisaca", "Cochabamba",
				"La Paz", "Oruro", "Pando",
				"Potosi", "Santa Cruz", "Tarija"
			};

			return boliviaStates;

		}else if(country=="chile"){
			String[] chileStates = {
				"Aysen", "Antofagasta", "Arica y Parinacota",
				"Atacama", "Biobio", "Coquimbo",
				"La Araucania", "Los Lagos", "Los Rios",
				"Magallanes", "Maule", "Nuble",
				"O'Higgins", "Santiago Metropolitan",
				"Tarapaca", "Valparaiso"
			};

			return chileStates;
		}
		else
			return null;
		
	}


}