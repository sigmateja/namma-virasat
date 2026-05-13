// ==================== DATA ====================
const sites = [
  {
    id: "SITE_001",
    nameEn: "Belur Chennakeshava Temple",
    nameKn: "ಬೇಲೂರು ಚೆನ್ನಕೇಶವ ದೇವಾಲಯ",
    district: "Hassan",
    districtKn: "ಹಾಸನ",
    dynasty: "Hoysala Empire, 1117 AD",
    dynastyKn: "ಹೊಯ್ಸಳ ಸಾಮ್ರಾಜ್ಯ, ೧೧೧೭ ಕ್ರಿ.ಶ",
    category: "Temple",
    distance: "2.3",
    img: "https://images.unsplash.com/photo-1621689369941-ce97eaebffdf?q=80&w=600&auto=format&fit=crop",
    history: "Built by King Vishnuvardhana to celebrate his victory over the Cholas, this temple took over 103 years to complete. The star-shaped platform and intricate friezes are engineering marvels.",
    historyKn: "ಚೋಳರ ಮೇಲಿನ ವಿಜಯದ ಸ್ಮರಣಾರ್ಥ ವಿಷ್ಣುವರ್ಧನ ರಾಜನಿಂದ ನಿರ್ಮಿಸಲ್ಪಟ್ಟ ಈ ದೇವಾಲಯ ಪೂರ್ಣಗೊಳ್ಳಲು ೧೦೩ ವರ್ಷಗಳಿಗಿಂತ ಹೆಚ್ಚು ಸಮಯ ಬೇಕಾಯಿತು. ನಕ್ಷತ್ರಾಕಾರದ ವೇದಿಕೆ ಮತ್ತು ಸೂಕ್ಷ್ಮ ಕೆತ್ತನೆಗಳು ಎಂಜಿನಿಯರಿಂಗ್ ಅದ್ಭುತಗಳಾಗಿವೆ.",
    architecture: "Star-shaped (stellate) platform, chloritic schite stone, 646 decorative panels, lathe-turned pillars",
    architectureKn: "ನಕ್ಷತ್ರಾಕಾರದ ವೇದಿಕೆ, ಬಳಪದ ಕಲ್ಲು, ೬೪೬ ಅಲಂಕಾರಿಕ ಫಲಕಗಳು, ಲೇತ್-ತಿರುಗಿಸಿದ ಕಂಬಗಳು",
    legend: "It is said that the chief sculptor Jakanachari was so proud of his work that his own son found a flaw — a secret sculpture of a crab hidden in the carvings.",
    legendKn: "ಮುಖ್ಯ ಶಿಲ್ಪಿ ಜಕಣಾಚಾರಿಗೆ ತನ್ನ ಕೆಲಸದ ಬಗ್ಗೆ ಎಷ್ಟು ಹೆಮ್ಮೆ ಇತ್ತೆಂದರೆ, ಅವನ ಸ್ವಂತ ಮಗನಿಗೆ ಕೆತ್ತನೆಗಳಲ್ಲಿ ಅಡಗಿರುವ ಏಡಿಯ ರಹಸ್ಯ ಶಿಲ್ಪದಲ್ಲಿ ಒಂದು ನ್ಯೂನತೆ ಕಂಡುಬಂದಿತು ಎಂದು ಹೇಳಲಾಗುತ್ತದೆ.",
    hiddenFact: "The temple has exactly 40 female bracket figures (Shala Bhanjika) and no two are identical.",
    hiddenFactKn: "ದೇವಾಲಯವು ನಿಖರವಾಗಿ ೪೦ ಸ್ತ್ರೀ ಬ್ರಾಕೆಟ್ ಆಕೃತಿಗಳನ್ನು (ಶಾಲ ಭಂಜಿಕಾ) ಹೊಂದಿದೆ ಮತ್ತು ಯಾವುದೇ ಎರಡು ಒಂದೇ ಆಗಿಲ್ಲ."
  },
  {
    id: "SITE_002",
    nameEn: "Hampi Virupaksha Temple",
    nameKn: "ಹಂಪಿ ವಿರೂಪಾಕ್ಷ ದೇವಾಲಯ",
    district: "Vijayanagara",
    districtKn: "ವಿಜಯನಗರ",
    dynasty: "Vijayanagara Empire, 7th Century",
    dynastyKn: "ವಿಜಯನಗರ ಸಾಮ್ರಾಜ್ಯ, ೭ ನೇ ಶತಮಾನ",
    category: "Temple",
    distance: "5.7",
    img: "https://images.unsplash.com/photo-1620766165457-a8025baa82e0?q=80&w=600&auto=format&fit=crop",
    history: "One of India's oldest continuously functioning temples, it was the royal temple of the Vijayanagara kings. The city of Hampi was once larger than Rome and London combined.",
    historyKn: "ಭಾರತದ ಅತ್ಯಂತ ಹಳೆಯ ನಿರಂತರವಾಗಿ ಕಾರ್ಯನಿರ್ವಹಿಸುವ ದೇವಾಲಯಗಳಲ್ಲಿ ಒಂದಾದ ಇದು ವಿಜಯನಗರ ರಾಜರ ರಾಜ ದೇವಾಲಯವಾಗಿತ್ತು. ಹಂಪಿ ನಗರವು ಒಮ್ಮೆ ರೋಮ್ ಮತ್ತು ಲಂಡನ್ ಎರಡನ್ನೂ ಸೇರಿಸಿದ್ದಕ್ಕಿಂತ ದೊಡ್ಡದಾಗಿತ್ತು.",
    architecture: "50-meter gopuram (tower), elephant stables nearby, pinhole camera effect in the main hall",
    architectureKn: "೫೦ ಮೀಟರ್ ಗೋಪುರ, ಹತ್ತಿರದ ಆನೆ ಲಾಯಗಳು, ಮುಖ್ಯ ಸಭಾಂಗಣದಲ್ಲಿ ಪಿನ್‌ಹೋಲ್ ಕ್ಯಾಮೆರಾ ಪರಿಣಾಮ",
    legend: "The temple's inner hall naturally projects an inverted image of the main tower onto the opposite wall — a phenomenon that baffled visitors for centuries.",
    legendKn: "ದೇವಾಲಯದ ಒಳ ಸಭಾಂಗಣವು ನೈಸರ್ಗಿಕವಾಗಿ ಮುಖ್ಯ ಗೋಪುರದ ತಲೆಕೆಳಗಾದ ಚಿತ್ರವನ್ನು ಎದುರಿನ ಗೋಡೆಯ ಮೇಲೆ ಪ್ರಕ್ಷೇಪಿಸುತ್ತದೆ - ಶತಮಾನಗಳಿಂದ ಸಂದರ್ಶಕರನ್ನು ಗೊಂದಲಗೊಳಿಸಿದ ವಿದ್ಯಮಾನ.",
    hiddenFact: "The main tower (gopuram) creates a natural pinhole camera effect, projecting an upside-down image of itself on the floor of the dark hall inside.",
    hiddenFactKn: "ಮುಖ್ಯ ಗೋಪುರವು ನೈಸರ್ಗಿಕ ಪಿನ್‌ಹೋಲ್ ಕ್ಯಾಮೆರಾ ಪರಿಣಾಮವನ್ನು ಸೃಷ್ಟಿಸುತ್ತದೆ, ಒಳಗಿನ ಕತ್ತಲ ಸಭಾಂಗಣದ ನೆಲದ ಮೇಲೆ ಅದರ ತಲೆಕೆಳಗಾದ ಚಿತ್ರವನ್ನು ಪ್ರಕ್ಷೇಪಿಸುತ್ತದೆ."
  },
  {
    id: "SITE_003",
    nameEn: "Badami Cave Temples",
    nameKn: "ಬಾದಾಮಿ ಗುಹಾ ದೇವಾಲಯಗಳು",
    district: "Bagalkot",
    districtKn: "ಬಾಗಲಕೋಟೆ",
    dynasty: "Chalukya Dynasty, 6th Century AD",
    dynastyKn: "ಚಾಲುಕ್ಯ ರಾಜವಂಶ, ೬ ನೇ ಶತಮಾನ ಕ್ರಿ.ಶ",
    category: "Temple",
    distance: "8.1",
    img: "https://images.unsplash.com/photo-1596484552834-6a58f850e0a1?q=80&w=600&auto=format&fit=crop",
    history: "Carved directly into a sandstone cliff face by the early Chalukya kings, these 4 caves represent the meeting point of Hindu, Jain, and Buddhist traditions under one royal patronage.",
    historyKn: "ಆರಂಭಿಕ ಚಾಲುಕ್ಯ ರಾಜರು ಮರಳುಗಲ್ಲಿನ ಬಂಡೆಯ ಮುಖಕ್ಕೆ ನೇರವಾಗಿ ಕೆತ್ತಿರುವ ಈ ೪ ಗುಹೆಗಳು ಒಂದೇ ರಾಜಮನೆತನದ ಆಶ್ರಯದಲ್ಲಿ ಹಿಂದೂ, ಜೈನ ಮತ್ತು ಬೌದ್ಧ ಸಂಪ್ರದಾಯಗಳ ಮಿಲನ ಬಿಂದುವನ್ನು ಪ್ರತಿನಿಧಿಸುತ್ತವೆ.",
    architecture: "Rock-cut architecture, Dravidian and Nagara style fusion, massive carved pillars with bracket capitals",
    architectureKn: "ರಾಕ್-ಕಟ್ ವಾಸ್ತುಶಿಲ್ಪ, ದ್ರಾವಿಡ ಮತ್ತು ನಾಗರ ಶೈಲಿಯ ಸಮ್ಮಿಳನ, ಬ್ರಾಕೆಟ್ ರಾಜಧಾನಿಗಳೊಂದಿಗೆ ಬೃಹತ್ ಕೆತ್ತಿದ ಕಂಬಗಳು",
    legend: "The town takes its name 'Vatapi' from a demon who was killed and digested by the sage Agastya — an event described in the Ramayana.",
    legendKn: "ರಾಮಾಯಣದಲ್ಲಿ ವಿವರಿಸಲಾದ ಘಟನೆಯಾದ ಅಗಸ್ತ್ಯ ಮುನಿಯಿಂದ ಕೊಲ್ಲಲ್ಪಟ್ಟ ಮತ್ತು ಜೀರ್ಣವಾದ ರಾಕ್ಷಸನಿಂದ ಈ ಪಟ್ಟಣವು 'ವಾತಾಪಿ' ಎಂಬ ಹೆಸರನ್ನು ಪಡೆದುಕೊಂಡಿದೆ.",
    hiddenFact: "Cave 3 contains the earliest known depiction of Lord Vishnu's Trivikrama (giant) form in Indian rock-cut art.",
    hiddenFactKn: "ಗುಹೆ ೩ ರಲ್ಲಿ ಭಾರತೀಯ ರಾಕ್-ಕಟ್ ಕಲೆಯಲ್ಲಿ ಭಗವಾನ್ ವಿಷ್ಣುವಿನ ತ್ರಿವಿಕ್ರಮ (ದೈತ್ಯ) ರೂಪದ ಅತ್ಯಂತ ಹಳೆಯ ಚಿತ್ರಣವಿದೆ."
  },
  {
    id: "SITE_004",
    nameEn: "Shravanabelagola Monolith",
    nameKn: "ಶ್ರವಣಬೆಳಗೊಳ ಗೊಮ್ಮಟೇಶ್ವರ",
    district: "Hassan",
    districtKn: "ಹಾಸನ",
    dynasty: "Western Ganga Dynasty, 981 AD",
    dynastyKn: "ಪಶ್ಚಿಮ ಗಂಗ ರಾಜವಂಶ, ೯೮೧ ಕ್ರಿ.ಶ",
    category: "Monolith",
    distance: "3.9",
    img: "https://upload.wikimedia.org/wikipedia/commons/e/e7/Gommateshvara_Statue%2C_Shravanabelagola.jpg",
    history: "Standing at 57 feet, the Gommateshvara (Bahubali) statue is the world's largest monolithic stone statue. Commissioned by the Ganga minister Chavundaraya, it has been a Jain pilgrimage site for over 1000 years.",
    historyKn: "೫೭ ಅಡಿ ಎತ್ತರದ ಗೊಮ್ಮಟೇಶ್ವರ (ಬಾಹುಬಲಿ) ಪ್ರತಿಮೆಯು ವಿಶ್ವದ ಅತಿದೊಡ್ಡ ಏಕಶಿಲಾ ಕಲ್ಲಿನ ಪ್ರತಿಮೆಯಾಗಿದೆ. ಗಂಗ ಮಂತ್ರಿ ಚಾವುಂಡರಾಯನಿಂದ ನಿಯೋಜಿಸಲ್ಪಟ್ಟ ಇದು ೧೦೦೦ ವರ್ಷಗಳಿಗೂ ಹೆಚ್ಚು ಕಾಲ ಜೈನ ತೀರ್ಥಯಾತ್ರಾ ಸ್ಥಳವಾಗಿದೆ.",
    architecture: "Single granite boulder, carved in situ on a hilltop, vines and ant-hills carved around feet symbolizing years of meditation",
    architectureKn: "ಒಂದೇ ಗ್ರಾನೈಟ್ ಬಂಡೆ, ಬೆಟ್ಟದ ಮೇಲೆ ಸ್ಥಳದಲ್ಲೇ ಕೆತ್ತಲಾಗಿದೆ, ವರ್ಷಗಳ ಧ್ಯಾನವನ್ನು ಸಂಕೇತಿಸುವ ಪಾದಗಳ ಸುತ್ತಲೂ ಬಳ್ಳಿಗಳು ಮತ್ತು ಇರುವೆ-ಬೆಟ್ಟಗಳನ್ನು ಕೆತ್ತಲಾಗಿದೆ",
    legend: "Bahubali stood in meditation for so long that creepers grew around his legs and anthills formed at his feet — the sculpture immortalizes this moment of supreme renunciation.",
    legendKn: "ಬಾಹುಬಲಿಯು ಎಷ್ಟೊಂದು ಕಾಲ ಧ್ಯಾನದಲ್ಲಿ ನಿಂತಿದ್ದನೆಂದರೆ ಅವನ ಕಾಲುಗಳ ಸುತ್ತಲೂ ಬಳ್ಳಿಗಳು ಬೆಳೆದವು ಮತ್ತು ಅವನ ಪಾದಗಳಲ್ಲಿ ಹುತ್ತಗಳು ರೂಪುಗೊಂಡವು - ಶಿಲ್ಪವು ಸರ್ವೋಚ್ಚ ತ್ಯಾಗದ ಈ ಕ್ಷಣವನ್ನು ಅಮರಗೊಳಿಸುತ್ತದೆ.",
    hiddenFact: "The Mahamastakabhisheka (head anointing) festival happens only once every 12 years and draws millions of pilgrims. The next one is expected around 2030.",
    hiddenFactKn: "ಮಹಾಮಸ್ತಕಾಭಿಷೇಕ ಹಬ್ಬವು ಪ್ರತಿ ೧೨ ವರ್ಷಗಳಿಗೊಮ್ಮೆ ಮಾತ್ರ ನಡೆಯುತ್ತದೆ ಮತ್ತು ಲಕ್ಷಾಂತರ ಯಾತ್ರಾರ್ಥಿಗಳನ್ನು ಸೆಳೆಯುತ್ತದೆ. ಮುಂದಿನದು ೨೦೩೦ ರ ಸುಮಾರಿಗೆ ನಿರೀಕ್ಷಿಸಲಾಗಿದೆ."
  },
  {
    id: "SITE_005",
    nameEn: "Aihole Durga Temple",
    nameKn: "ಐಹೊಳೆ ದುರ್ಗಾ ದೇವಾಲಯ",
    district: "Bagalkot",
    districtKn: "ಬಾಗಲಕೋಟೆ",
    dynasty: "Early Chalukya Dynasty, 5th–8th Century AD",
    dynastyKn: "ಆರಂಭಿಕ ಚಾಲುಕ್ಯ ರಾಜವಂಶ, ೫-೮ ನೇ ಶತಮಾನ ಕ್ರಿ.ಶ",
    category: "Temple",
    distance: "6.4",
    img: "https://upload.wikimedia.org/wikipedia/commons/e/ee/1_The_Durga_temple%2C_Aihole.jpg",
    history: "Aihole is called the 'Cradle of Indian Architecture' — it was the experimental workshop where Chalukya architects invented and refined temple design styles that spread across all of South Asia.",
    historyKn: "ಐಹೊಳೆಯನ್ನು 'ಭಾರತೀಯ ವಾಸ್ತುಶಿಲ್ಪದ ತೊಟ್ಟಿಲು' ಎಂದು ಕರೆಯಲಾಗುತ್ತದೆ - ಇದು ಪ್ರಾಯೋಗಿಕ ಕಾರ್ಯಾಗಾರವಾಗಿದ್ದು, ಅಲ್ಲಿ ಚಾಲುಕ್ಯ ವಾಸ್ತುಶಿಲ್ಪಿಗಳು ದಕ್ಷಿಣ ಏಷ್ಯಾದಾದ್ಯಂತ ಹರಡಿದ ದೇವಾಲಯ ವಿನ್ಯಾಸ ಶೈಲಿಗಳನ್ನು ಕಂಡುಹಿಡಿದರು ಮತ್ತು ಸಂಸ್ಕರಿಸಿದರು.",
    architecture: "Apsidal (semi-circular) plan, earliest known use of the shikhara tower, combines Buddhist chaitya hall with Hindu temple elements",
    architectureKn: "ಆಪ್ಸಿಡಲ್ (ಅರೆ-ವೃತ್ತಾಕಾರದ) ಯೋಜನೆ, ಶಿಖರ ಗೋಪುರದ ಅತ್ಯಂತ ಹಳೆಯ ಬಳಕೆಯು, ಬೌದ್ಧ ಚೈತ್ಯ ಸಭಾಂಗಣವನ್ನು ಹಿಂದೂ ದೇವಾಲಯದ ಅಂಶಗಳೊಂದಿಗೆ ಸಂಯೋಜಿಸುತ್ತದೆ",
    legend: "The name 'Aihole' derives from 'Ayvalli' — a woman who is said to have washed the blood off Parashurama's axe here after he vanquished the Kshatriyas, turning the river red.",
    legendKn: "'ಐಹೊಳೆ' ಎಂಬ ಹೆಸರು 'ಅಯ್ವಳ್ಳಿ' ಯಿಂದ ಬಂದಿದೆ - ಪರಶುರಾಮನು ಕ್ಷತ್ರಿಯರನ್ನು ಸೋಲಿಸಿದ ನಂತರ ತನ್ನ ಕೊಡಲಿಯ ರಕ್ತವನ್ನು ಇಲ್ಲಿ ತೊಳೆದಳು, ನದಿಯನ್ನು ಕೆಂಪಾಗಿಸಿದಳು ಎಂದು ಹೇಳಲಾಗುವ ಮಹಿಳೆ.",
    hiddenFact: "Aihole contains over 125 temples in a 5km radius, built over 600 years as a living architectural laboratory. Each temple tried a different style.",
    hiddenFactKn: "ಐಹೊಳೆ ೫ ಕಿಮೀ ವ್ಯಾಪ್ತಿಯಲ್ಲಿ ೧೨೫ ಕ್ಕೂ ಹೆಚ್ಚು ದೇವಾಲಯಗಳನ್ನು ಹೊಂದಿದೆ, ೬೦೦ ವರ್ಷಗಳ ಕಾಲ ಜೀವಂತ ವಾಸ್ತುಶಿಲ್ಪದ ಪ್ರಯೋಗಾಲಯವಾಗಿ ನಿರ್ಮಿಸಲಾಗಿದೆ. ಪ್ರತಿಯೊಂದು ದೇವಾಲಯವು ವಿಭಿನ್ನ ಶೈಲಿಯನ್ನು ಪ್ರಯತ್ನಿಸಿತು."
  },
  {
    id: "SITE_006",
    nameEn: "Pattadakal Temple Complex",
    nameKn: "ಪಟ್ಟದಕಲ್ಲು ದೇವಾಲಯ ಸಮೂಹ",
    district: "Bagalkot",
    districtKn: "ಬಾಗಲಕೋಟೆ",
    dynasty: "Chalukya Dynasty, 7th–8th Century AD",
    dynastyKn: "ಚಾಲುಕ್ಯ ರಾಜವಂಶ, ೭-೮ ನೇ ಶತಮಾನ ಕ್ರಿ.ಶ",
    category: "Temple",
    distance: "7.2",
    img: "https://upload.wikimedia.org/wikipedia/commons/1/14/Pattadakal_temple_complex.jpg",
    history: "A UNESCO World Heritage Site, Pattadakal was the ceremonial coronation site of the Chalukya kings. Its 10 temples are a unique ensemble of North Indian (Nagara) and South Indian (Dravidian) styles side by side.",
    historyKn: "ಯುನೆಸ್ಕೋ ವಿಶ್ವ ಪರಂಪರೆಯ ತಾಣವಾದ ಪಟ್ಟದಕಲ್ಲು ಚಾಲುಕ್ಯ ರಾಜರ ವಿಧ್ಯುಕ್ತ ಪಟ್ಟಾಭಿಷೇಕದ ಸ್ಥಳವಾಗಿತ್ತು. ಇದರ ೧೦ ದೇವಾಲಯಗಳು ಉತ್ತರ ಭಾರತೀಯ (ನಾಗರ) ಮತ್ತು ದಕ್ಷಿಣ ಭಾರತೀಯ (ದ್ರಾವಿಡ) ಶೈಲಿಗಳ ವಿಶಿಷ್ಟ ಸಮೂಹವಾಗಿದೆ.",
    architecture: "UNESCO Heritage Site, fusion of Nagara and Dravida styles, the Virupaksha Temple here inspired the design of Kailasa Temple at Ellora",
    architectureKn: "ಯುನೆಸ್ಕೋ ಹೆರಿಟೇಜ್ ಸೈಟ್, ನಾಗರ ಮತ್ತು ದ್ರಾವಿಡ ಶೈಲಿಗಳ ಸಮ್ಮಿಳನ, ಇಲ್ಲಿನ ವಿರೂಪಾಕ್ಷ ದೇವಾಲಯವು ಎಲ್ಲೋರಾದ ಕೈಲಾಸ ದೇವಾಲಯದ ವಿನ್ಯಾಸಕ್ಕೆ ಸ್ಫೂರ್ತಿ ನೀಡಿತು",
    legend: "Queen Lokamahadevi built the great Virupaksha Temple in 740 AD to celebrate her husband's military victories — she personally oversaw its construction and her portrait is carved inside.",
    legendKn: "ರಾಣಿ ಲೋಕಮಹಾದೇವಿಯು ತನ್ನ ಪತಿಯ ಮಿಲಿಟರಿ ವಿಜಯಗಳನ್ನು ಆಚರಿಸಲು ಕ್ರಿ.ಶ ೭೪೦ ರಲ್ಲಿ ಮಹಾನ್ ವಿರೂಪಾಕ್ಷ ದೇವಾಲಯವನ್ನು ನಿರ್ಮಿಸಿದಳು - ಅವಳು ಅದರ ನಿರ್ಮಾಣವನ್ನು ವೈಯಕ್ತಿಕವಾಗಿ ನೋಡಿಕೊಳ್ಳುತ್ತಿದ್ದಳು ಮತ್ತು ಅವಳ ಭಾವಚಿತ್ರವನ್ನು ಒಳಗೆ ಕೆತ್ತಲಾಗಿದೆ.",
    hiddenFact: "The Kailasa Temple at Ellora — one of the world's greatest architectural achievements — was directly modeled after the Virupaksha Temple at Pattadakal.",
    hiddenFactKn: "ಎಲ್ಲೋರಾದ ಕೈಲಾಸ ದೇವಾಲಯ - ವಿಶ್ವದ ಶ್ರೇಷ್ಠ ವಾಸ್ತುಶಿಲ್ಪದ ಸಾಧನೆಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ - ಪಟ್ಟದಕಲ್ಲಿನ ವಿರೂಪಾಕ್ಷ ದೇವಾಲಯದ ಮಾದರಿಯಲ್ಲಿದೆ."
  }
];

// ==================== STATE ====================
let currentLang = 'en'; // 'en' or 'kn'
let visitedSites = JSON.parse(localStorage.getItem('virasatVisited')) || {};
let unlockedFacts = JSON.parse(localStorage.getItem('virasatFacts')) || {};
let currentFilter = 'All';
let currentSearch = '';
let currentSiteId = null;
let currentTab = 'history';
let isAudioPlaying = false;
let audioSimTimer = null;

// ==================== INITIALIZATION ====================
document.addEventListener('DOMContentLoaded', () => {
  // Splash Screen Logic
  setTimeout(() => {
    const splash = document.getElementById('splash-screen');
    splash.style.opacity = '0';
    setTimeout(() => {
      splash.style.display = 'none';
      document.getElementById('app').classList.remove('hidden');
      renderHomeGrid();
      updatePassportUI();
      applyLanguage();
    }, 500);
  }, 2500);

  // Setup Scanner Demo Grid
  renderDemoGrid();
});

// ==================== NAVIGATION ====================
function navigateTo(screenId) {
  // Hide all screens
  document.querySelectorAll('.screen').forEach(s => s.classList.remove('active'));
  // Update nav buttons
  document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));
  
  if(screenId !== 'detail') {
    document.getElementById(`nav-${screenId}`).classList.add('active');
  }

  // Show target screen
  document.getElementById(`screen-${screenId}`).classList.add('active');

  // Screen specific actions
  if (screenId === 'scanner') {
    startScanner();
  } else {
    stopScanner();
  }

  if (screenId === 'passport') {
    updatePassportUI();
  }
  
  if (screenId === 'home') {
      renderHomeGrid();
  }
  
  // Stop audio if navigating away from detail
  if(screenId !== 'detail' && isAudioPlaying) {
      toggleAudio();
  }
}

function goBack() {
  navigateTo('home');
}

// ==================== HOME SCREEN ====================
function renderHomeGrid() {
  const grid = document.getElementById('site-grid');
  const noResults = document.getElementById('no-results');
  grid.innerHTML = '';

  let filtered = sites.filter(site => {
    let matchCat = currentFilter === 'All' || site.category === currentFilter;
    let searchLower = currentSearch.toLowerCase();
    let matchSearch = site.nameEn.toLowerCase().includes(searchLower) || 
                      site.nameKn.includes(searchLower) ||
                      site.district.toLowerCase().includes(searchLower) ||
                      site.districtKn.includes(searchLower);
    return matchCat && matchSearch;
  });

  if (filtered.length === 0) {
    grid.style.display = 'none';
    noResults.classList.remove('hidden');
    // Update no results text based on language
    noResults.querySelector('p').innerText = currentLang === 'en' 
        ? '🔍 No sites found. Try a different search.' 
        : '🔍 ಯಾವುದೇ ತಾಣಗಳು ಕಂಡುಬಂದಿಲ್ಲ. ಬೇರೆ ಹುಡುಕಾಟವನ್ನು ಪ್ರಯತ್ನಿಸಿ.';
  } else {
    grid.style.display = 'grid';
    noResults.classList.add('hidden');
    filtered.forEach(site => {
      const isVisited = visitedSites[site.id];
      const name = currentLang === 'en' ? site.nameEn : site.nameKn;
      const district = currentLang === 'en' ? site.district : site.districtKn;
      
      const card = document.createElement('div');
      card.className = 'site-card';
      card.onclick = () => openSiteDetail(site.id);
      
      card.innerHTML = `
        <div class="card-img" style="background-image: url('${site.img}')">
          <div class="card-distance">📍 ${site.distance} km</div>
        </div>
        <div class="card-content">
          <div class="card-badge">${isVisited ? '✅ Visited' : getCategoryIcon(site.category) + ' ' + site.category}</div>
          <h3 class="card-title ${currentLang === 'kn' ? 'kannada-text' : ''}">${name}</h3>
          <p class="card-title-kn">${currentLang === 'en' ? site.nameKn : site.nameEn}</p>
          <p class="card-location">🗺️ ${district}</p>
        </div>
      `;
      grid.appendChild(card);
    });
  }
}

function getCategoryIcon(cat) {
  if(cat === 'Temple') return '🛕';
  if(cat === 'Fort') return '🏰';
  if(cat === 'Monolith') return '🗿';
  return '🏛️';
}

function setFilter(filter, element) {
  document.querySelectorAll('.chip').forEach(c => c.classList.remove('active'));
  element.classList.add('active');
  currentFilter = filter;
  renderHomeGrid();
}

function filterSites() {
  currentSearch = document.getElementById('search-input').value;
  renderHomeGrid();
}

// ==================== DETAIL SCREEN ====================
function openSiteDetail(id) {
  currentSiteId = id;
  const site = sites.find(s => s.id === id);
  if (!site) return;

  updateDetailUI();
  
  // Reset audio
  isAudioPlaying = false;
  document.getElementById('btn-audio').classList.remove('playing');
  document.getElementById('audio-icon').innerText = '▶';
  clearInterval(audioSimTimer);
  
  // Reset tabs
  document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
  document.getElementById('tab-history').classList.add('active');
  switchTab('history', document.getElementById('tab-history'));

  navigateTo('detail');
}

function updateDetailUI() {
  const site = sites.find(s => s.id === currentSiteId);
  if(!site) return;

  const isKn = currentLang === 'kn';
  
  document.getElementById('detail-hero').style.backgroundImage = `url('${site.img}')`;
  document.getElementById('detail-name-en').innerText = isKn ? site.nameKn : site.nameEn;
  document.getElementById('detail-name-en').className = `detail-name-en ${isKn ? 'kannada-text' : ''}`;
  document.getElementById('detail-name-kn').innerText = isKn ? site.nameEn : site.nameKn;
  document.getElementById('detail-dynasty').innerText = isKn ? site.dynastyKn : site.dynasty;
  
  document.getElementById('detail-badges').innerHTML = `
    <span class="detail-badge">${getCategoryIcon(site.category)} ${site.category}</span>
    <span class="detail-badge">📍 ${site.distance} km</span>
  `;

  // Update button language
  document.getElementById('btn-detail-lang').innerText = isKn ? 'English' : 'ಕನ್ನಡ';
  
  const audioBtn = document.getElementById('btn-audio');
  audioBtn.innerHTML = `<span id="audio-icon">${isAudioPlaying ? '⏸' : '▶'}</span> ${isKn ? 'ಆಡಿಯೋ ಗೈಡ್' : 'Audio Guide'}`;

  // Update check-in button
  const checkinBtn = document.getElementById('btn-checkin');
  if (visitedSites[currentSiteId]) {
    checkinBtn.classList.add('visited');
    checkinBtn.innerHTML = isKn ? '✓ ಭೇಟಿ ನೀಡಲಾಗಿದೆ' : '✓ Visited';
    checkinBtn.onclick = null; // Disable if already visited
  } else {
    checkinBtn.classList.remove('visited');
    checkinBtn.innerHTML = isKn ? '📍 ಇಲ್ಲಿ ಚೆಕ್-ಇನ್ ಮಾಡಿ' : '📍 Check In Here';
    checkinBtn.onclick = checkIn;
  }

  // Update Hidden Fact
  if (unlockedFacts[currentSiteId]) {
    document.getElementById('hidden-fact-locked').classList.add('hidden');
    document.getElementById('hidden-fact-unlocked').classList.remove('hidden');
    document.getElementById('fact-text').innerText = isKn ? site.hiddenFactKn : site.hiddenFact;
    document.getElementById('fact-text').className = `fact-text ${isKn ? 'kannada-text' : ''}`;
    
    // update label lang
    document.querySelector('.fact-unlocked-label').innerText = isKn ? 'ಗುಪ್ತ ಸತ್ಯ ಅನ್‌ಲಾಕ್ ಆಗಿದೆ!' : 'Hidden Fact Unlocked!';
  } else {
    document.getElementById('hidden-fact-locked').classList.remove('hidden');
    document.getElementById('hidden-fact-unlocked').classList.add('hidden');
    
    // update lock text lang
    document.querySelector('.fact-lock-text').innerText = isKn ? 'ಗುಪ್ತ ಸತ್ಯ' : 'Hidden Fact';
    document.querySelector('.fact-blurred').innerText = isKn ? 'ಈ ಸ್ಮಾರಕದ ಬಗ್ಗೆ ರಹಸ್ಯ ಸತ್ಯವನ್ನು ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಪರಂಪರೆಯ ತಾಣದಲ್ಲಿರುವ QR ಕೋಡ್ ಅನ್ನು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ!' : 'Scan the QR code at the heritage site to unlock a secret fact about this monument!';
    document.querySelector('.btn-scan-qr').innerText = isKn ? '📷 ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ' : '📷 Scan QR to Unlock';
  }

  // Update Tab Names
  document.getElementById('tab-history').innerText = isKn ? 'ಇತಿಹಾಸ' : 'History';
  document.getElementById('tab-architecture').innerText = isKn ? 'ವಾಸ್ತುಶಿಲ್ಪ' : 'Architecture';
  document.getElementById('tab-legend').innerText = isKn ? 'ದಂತಕಥೆ' : 'Legend';
  
  // Re-render current tab content to reflect language
  switchTab(currentTab, document.querySelector(`.tab.active`));
}

function switchTab(tabId, el) {
  document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
  if(el) el.classList.add('active');
  currentTab = tabId;

  const site = sites.find(s => s.id === currentSiteId);
  const contentEl = document.getElementById('tab-content');
  const isKn = currentLang === 'kn';
  
  let content = '';
  if (tabId === 'history') content = isKn ? site.historyKn : site.history;
  if (tabId === 'architecture') content = isKn ? site.architectureKn : site.architecture;
  if (tabId === 'legend') content = isKn ? site.legendKn : site.legend;

  contentEl.innerHTML = `<p class="${isKn ? 'kannada-text' : ''}">${content}</p>`;
}

function toggleDetailLang() {
  currentLang = currentLang === 'en' ? 'kn' : 'en';
  // sync global toggle
  document.getElementById('global-lang-toggle').checked = (currentLang === 'kn');
  applyLanguage();
  updateDetailUI();
}

function toggleAudio() {
  isAudioPlaying = !isAudioPlaying;
  const btn = document.getElementById('btn-audio');
  const icon = document.getElementById('audio-icon');
  
  if (isAudioPlaying) {
    btn.classList.add('playing');
    icon.innerText = '⏸';
    // Simulate audio playback progress
    audioSimTimer = setInterval(() => {
       // visual effect only
       btn.style.boxShadow = `0 0 ${Math.random()*10+5}px var(--color-primary)`;
    }, 200);
  } else {
    btn.classList.remove('playing');
    icon.innerText = '▶';
    clearInterval(audioSimTimer);
    btn.style.boxShadow = '';
  }
}

function checkIn() {
  if (!currentSiteId) return;
  
  const site = sites.find(s => s.id === currentSiteId);
  visitedSites[currentSiteId] = {
    date: new Date().toISOString(),
    nameEn: site.nameEn,
    nameKn: site.nameKn,
    district: site.district,
    districtKn: site.districtKn
  };
  
  localStorage.setItem('virasatVisited', JSON.stringify(visitedSites));
  updateDetailUI();
  showToast(currentLang === 'en' ? 'Checked in successfully! 🎉' : 'ಚೆಕ್-ಇನ್ ಯಶಸ್ವಿಯಾಗಿದೆ! 🎉');
}

// ==================== QR SCANNER ====================
let videoStream = null;
let scanningInterval = null;

function startScanner() {
  const video = document.getElementById('qr-video');
  const canvasElement = document.getElementById('qr-canvas');
  const canvas = canvasElement.getContext('2d', { willReadFrequently: true });

  // Reset hints
  document.getElementById('scanner-hint').innerText = currentLang === 'en' ? 'Align the QR code within the frame' : 'QR ಕೋಡ್ ಅನ್ನು ಫ್ರೇಮ್ ಒಳಗೆ ಹೊಂದಿಸಿ';
  document.getElementById('scanner-subtitle').innerText = currentLang === 'en' ? 'Point at the site QR code' : 'ಸೈಟ್ QR ಕೋಡ್ ಕಡೆಗೆ ತೋರಿಸಿ';

  navigator.mediaDevices.getUserMedia({ video: { facingMode: "environment" } })
    .then(function(stream) {
      videoStream = stream;
      video.srcObject = stream;
      video.setAttribute("playsinline", true);
      video.play();
      scanningInterval = requestAnimationFrame(tick);
    })
    .catch(function(err) {
      console.warn("Camera access denied or unavailable", err);
      document.getElementById('scanner-hint').innerText = "Camera access unavailable. Use demo buttons below.";
    });

  function tick() {
    if (video.readyState === video.HAVE_ENOUGH_DATA) {
      canvasElement.height = video.videoHeight;
      canvasElement.width = video.videoWidth;
      canvas.drawImage(video, 0, 0, canvasElement.width, canvasElement.height);
      const imageData = canvas.getImageData(0, 0, canvasElement.width, canvasElement.height);
      
      // Ensure jsQR is loaded
      if (typeof jsQR !== 'undefined') {
          const code = jsQR(imageData.data, imageData.width, imageData.height, {
            inversionAttempts: "dontInvert",
          });
          if (code) {
            handleQRResult(code.data);
            return; // stop scanning if found
          }
      }
    }
    scanningInterval = requestAnimationFrame(tick);
  }
}

function stopScanner() {
  if (videoStream) {
    videoStream.getTracks().forEach(track => track.stop());
    videoStream = null;
  }
  if (scanningInterval) {
    cancelAnimationFrame(scanningInterval);
  }
}

function handleQRResult(data) {
  stopScanner(); // Stop immediately
  
  const site = sites.find(s => s.id === data);
  if (site) {
    // Unlock fact
    unlockedFacts[site.id] = true;
    localStorage.setItem('virasatFacts', JSON.stringify(unlockedFacts));
    
    // Also auto check-in
    if (!visitedSites[site.id]) {
      visitedSites[site.id] = {
        date: new Date().toISOString(),
        nameEn: site.nameEn,
        nameKn: site.nameKn,
        district: site.district,
        districtKn: site.districtKn
      };
      localStorage.setItem('virasatVisited', JSON.stringify(visitedSites));
    }

    showToast(currentLang === 'en' ? 'Secret Fact Unlocked! ✨' : 'ರಹಸ್ಯ ಸತ್ಯ ಅನ್‌ಲಾಕ್ ಆಗಿದೆ! ✨');
    
    // Navigate to detail page
    setTimeout(() => {
        openSiteDetail(site.id);
    }, 1000);
  } else {
    showToast(currentLang === 'en' ? 'Invalid Heritage QR Code ❌' : 'ಅಮಾನ್ಯ ಪರಂಪರೆ QR ಕೋಡ್ ❌');
    setTimeout(startScanner, 2000); // Resume scanning
  }
}

function renderDemoGrid() {
  const grid = document.getElementById('demo-qr-grid');
  sites.forEach(site => {
    const btn = document.createElement('button');
    btn.className = 'demo-qr-btn';
    btn.innerText = `Scan ${site.id}`;
    btn.onclick = () => handleQRResult(site.id);
    grid.appendChild(btn);
  });
}

function showToast(msg) {
  const toast = document.getElementById('scan-toast');
  toast.innerText = msg;
  toast.classList.remove('hidden');
  toast.style.animation = 'fadeIn 0.3s';
  
  setTimeout(() => {
    toast.style.animation = 'fadeIn 0.3s reverse forwards';
    setTimeout(() => toast.classList.add('hidden'), 300);
  }, 3000);
}

// ==================== PASSPORT SCREEN ====================
function updatePassportUI() {
  const body = document.getElementById('passport-body');
  body.innerHTML = '';
  
  const visitedKeys = Object.keys(visitedSites);
  const totalVisited = visitedKeys.length;
  const isKn = currentLang === 'kn';
  
  // Update Header
  document.getElementById('passport-title').innerText = isKn ? 'ನನ್ನ ಪರಂಪರೆಯ ಪ್ರಯಾಣ' : 'My Heritage Journey';
  document.getElementById('passport-count-label').innerText = isKn ? `${totalVisited} ತಾಣಗಳಿಗೆ ಭೇಟಿ ನೀಡಲಾಗಿದೆ` : `${totalVisited} sites visited`;
  
  const progressPercent = (totalVisited / sites.length) * 100;
  document.getElementById('passport-progress-fill').style.width = `${progressPercent}%`;
  document.getElementById('passport-progress-text').innerText = isKn ? `೬ ರಲ್ಲಿ ${totalVisited} ತಾಣಗಳನ್ನು ಅನ್ವೇಷಿಸಲಾಗಿದೆ` : `${totalVisited} of 6 sites explored`;

  if (totalVisited === 0) {
    body.innerHTML = `
      <div class="passport-empty">
        <div class="empty-illustration">🧳</div>
        <p>${isKn ? 'ನಿಮ್ಮ ಪಾಸ್‌ಪೋರ್ಟ್ ಖಾಲಿಯಾಗಿದೆ — ಅನ್ವೇಷಿಸಲು ಪ್ರಾರಂಭಿಸಿ!' : 'Your passport is empty — start exploring!'}</p>
      </div>
    `;
    return;
  }

  // Render stamps
  visitedKeys.forEach(id => {
    const data = visitedSites[id];
    const dateObj = new Date(data.date);
    const dateStr = dateObj.toLocaleDateString(isKn ? 'kn-IN' : 'en-IN', { day: 'numeric', month: 'short', year: 'numeric' });
    
    const card = document.createElement('div');
    card.className = 'stamp-card';
    card.innerHTML = `
      <div class="stamp-icon">🏛️</div>
      <div class="stamp-details">
        <h4 class="${isKn ? 'kannada-text' : ''}">${isKn ? data.nameKn : data.nameEn}</h4>
        <p>📍 ${isKn ? data.districtKn : data.district}</p>
        <p class="stamp-date">${isKn ? 'ಭೇಟಿ ನೀಡಿದ ದಿನಾಂಕ:' : 'Visited:'} ${dateStr}</p>
      </div>
    `;
    body.appendChild(card);
  });
}

// ==================== GLOBAL LANGUAGE TOGGLE ====================
function toggleGlobalLang() {
  const toggle = document.getElementById('global-lang-toggle');
  currentLang = toggle.checked ? 'kn' : 'en';
  applyLanguage();
}

function applyLanguage() {
  const isKn = currentLang === 'kn';
  
  // Bottom Nav
  document.querySelectorAll('.nav-label').forEach(el => {
    el.innerText = isKn ? el.getAttribute('data-kn') : el.getAttribute('data-en');
  });

  // Home Screen
  document.getElementById('home-subtitle').innerText = isKn ? 'ಹತ್ತಿರದ ಪರಂಪರೆಯನ್ನು ಅನ್ವೇಷಿಸಿ' : 'Discover nearby heritage';
  document.getElementById('search-input').placeholder = isKn ? 'ತಾಣಗಳು ಅಥವಾ ಜಿಲ್ಲೆಯನ್ನು ಹುಡುಕಿ...' : 'Search sites or district...';
  
  const chips = document.querySelectorAll('.chip');
  chips[0].innerText = isKn ? 'ಎಲ್ಲಾ' : 'All';
  chips[1].innerText = isKn ? '🛕 ದೇವಾಲಯ' : '🛕 Temple';
  chips[2].innerText = isKn ? '🏰 ಕೋಟೆ' : '🏰 Fort';
  chips[3].innerText = isKn ? '🗿 ಏಕಶಿಲೆ' : '🗿 Monolith';
  
  // About Screen
  document.querySelector('.about-tagline').innerHTML = isKn 
    ? "ಕರ್ನಾಟಕದ ನಾಗರಿಕತೆಯ ನೆನಪನ್ನು ಉಳಿಸುವುದು,<br>ಒಂದು ಸಮಯದಲ್ಲಿ ಒಂದು ಸ್ಮಾರಕ" 
    : "Preserving Karnataka's civilizational memory,<br>one monument at a time";
    
  document.getElementById('about-how-title').innerText = isKn ? 'ಬಳಸುವುದು ಹೇಗೆ' : 'How to Use';
  document.getElementById('step1').innerHTML = isKn 
    ? "ನಿಮ್ಮ ಹತ್ತಿರವಿರುವ ಕರ್ನಾಟಕದ ಪರಂಪರೆಯ ತಾಣಗಳನ್ನು ಅನ್ವೇಷಿಸಲು <strong>ಅನ್ವೇಷಿಸಿ</strong> ಟ್ಯಾಪ್ ಮಾಡಿ" 
    : "Tap <strong>Discover</strong> to explore Karnataka's heritage sites near you";
  document.getElementById('step2').innerHTML = isKn 
    ? "ಸೈಟ್‌ಗೆ ಭೇಟಿ ನೀಡಿ, <strong>ಚೆಕ್-ಇನ್</strong> ಟ್ಯಾಪ್ ಮಾಡಿ, ಮತ್ತು ಗುಪ್ತ ಸತ್ಯಗಳನ್ನು ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಸೈಟ್‌ನಲ್ಲಿರುವ QR ಕೋಡ್ ಅನ್ನು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ" 
    : "Visit a site, tap <strong>Check In</strong>, and scan the on-site QR code to unlock hidden facts";
  document.getElementById('step3').innerHTML = isKn 
    ? "ನಿಮ್ಮ <strong>ಪ್ರಯಾಣದ ಪಾಸ್‌ಪೋರ್ಟ್</strong> ನಲ್ಲಿ ಸ್ಟ್ಯಾಂಪ್‌ಗಳನ್ನು ಸಂಗ್ರಹಿಸಿ ಮತ್ತು ಎಲ್ಲಾ 6 ಸೈಟ್‌ಗಳನ್ನು ಪೂರ್ಣಗೊಳಿಸಿ!" 
    : "Collect stamps in your <strong>Travel Passport</strong> and complete all 6 sites!";
    
  document.getElementById('about-lang-title').innerText = isKn ? 'ಭಾಷೆಯ ಆದ್ಯತೆ' : 'Language Preference';
  document.querySelector('.credits-section h3').innerText = isKn ? 'ಕ್ರೆಡಿಟ್ಸ್' : 'Credits';
  document.querySelector('.credits-love').innerText = isKn ? 'ಕರ್ನಾಟಕದ ಪರಂಪರೆಗಾಗಿ ❤️ ಯೊಂದಿಗೆ ಮಾಡಲಾಗಿದೆ' : 'Made with ❤️ for Karnataka\'s heritage';

  // Manual Scanner text
  document.querySelector('.manual-label').innerText = isKn ? '— ಅಥವಾ ಡೆಮೊ ಪ್ರಯತ್ನಿಸಿ —' : '— or try a demo —';

  // Re-render current screens if needed
  renderHomeGrid();
  updatePassportUI();
  
  if (currentSiteId) {
    updateDetailUI();
  }
}
