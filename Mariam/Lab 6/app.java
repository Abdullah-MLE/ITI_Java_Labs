import java.util.List;

public class app {
    
    public  static  void main(String args[]){
      Dictionary d=new Dictionary();
         List <String> words=List.of(
            "apple", "anchor", "atlas", "amber", "apex", "aurora", "archive", "alloy", "alpine", "axiom",
            "babble", "bacon", "badge", "baffle", "bagel", "balm", "bamboo", "banter", "beacon", "beaver", "bedrock", "breeze", "brisk", "bronze", "bubble",
            "cable", "cactus", "calendar", "camera", "canvas", "capture", "castle", "catalyst", "cloud", "comet",
            "dawn", "desk", "drum", "dusk", "draft", "dive", "dizzy", "durable",
            "eagle", "earth", "echo", "edit", "educate", "elephant", "emerald", "energy", "engine", "escape", "example", "explore",
            "fabric", "falcon", "fervent", "fissure", "flamingo", "fable", "fluster", "fountain", "fathom", "frost",
            "gadget", "galaxy", "garden", "garlic", "gentle", "glacier", "globe", "glow", "gratitude", "gravity",
            "habitat", "hammer", "harbor", "harmony", "harvest", "hazel", "header", "helium", "helmet", "horizon", "hybrid", "hygiene",
            "ice", "idea", "iconic", "iguana", "imagine", "impala", "ink", "inspire", "invent", "island",
            "jab", "jacket", "jade", "jaguar", "jail", "jam", "jar", "jargon", "jasmine", "jaw", "jazz", "jealous", "jeans", "jelly", "jest", "jet", "jewel", "jigsaw", "jinx", "job", "jog",
            "kayak", "keen", "keep", "kettle", "keyboard", "kick", "kindle", "kinetic", "kingly", "kiosk", "kite", "kitten",
            "lemon", "lamp", "lantern", "leaf", "legend", 
            "mango", "map", "marble", "market", "matrix", "meadow", "melon", "mentor", "mercury", "meteor", "method", "mirror",
            "name", "nature", "navel", "new", "night", "noble", "node", "noon", "novel", "number", "nurse", "nut",
            "oak", "oasis", "object", "ocean", "octopus", "offer", "office", "olive", "onion", "open", "opera", "opinion", "option", "orbit", "orange",
            "panda", "paper", "parcel", "parlor", "pascal", "pastel", "patrol", "pepper", "phases", "picket",
            "quail", "quaint", "quality", "quantum", "quarrel", "quartz", "queen", "query", "quest", "queue", "quick", "quiet",
            "rabbit", "radar", "radio", "rain", "rainbow", "random", "range", "rapid", "rare", "rat", "ratio", "raven", "raw", "ray", "reach", "react", "read", "ready", "real", "reason", "recall", "record", "recover", "red", "reduce", "reflect", "reform", "region", "register",
            "sun", "star", "stone", "stream", "spark", "shadow", "signal", "sample", "script", "system", "sand", "seed", "sky", "snow", "song", "storm", "street", "summit",
            "table", "tiger", "ticket", "time", "toast", "token", "tower", "train", "tree", "trust", "tunnel",
            "umbrella", "unicorn", "uniform", "union", "unique", "unit", "universe", "university", "unknown", "unlock", "update", "upgrade",
            "vacation", "valley", "value", "van", "vanilla", "vapor", "variable", "vase", "vast", "vault",
            "wagon", "wallet", "wander", "warm", "watch", "water", "wave", "weather", "web", "week", "weight", "welcome",
            "xray", "xenon", "xerox", "xylem", "xylophone", "xeric", "xenial", "xiphoid", "xanthic", "xyster",
            "yacht", "yak", "yam", "yard", "yarn", "yawn", "year", "yeast", "yell", "yellow", "yes", "yesterday", "yet", "yeti", "yield", "yoga", "yogurt", "yoke", "yolk", "young", "youth", "yucca", "yummy",
            "zebra", "zeal", "zen", "zenith", "zephyr", "zero", "zest", "zesty", "zilch", "zillion", "zinc", "zip", "zigzag", "zodiac", "zombie", "zone", "zoom", "zucchini"
        );
        
        for (String word : words) {
            d.addWord(word);
        }


      d.printKeyWithValue();
      d.printKeyByGivenValue('D');

    }
}