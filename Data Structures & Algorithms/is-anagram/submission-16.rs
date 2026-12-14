impl Solution {
    pub fn is_anagram(s: String, t: String) -> bool {
        if s.chars().count() != t.chars().count() {
            return false
        }
        
        let mut char_to_freq: HashMap<char, i32> = HashMap::new();

        for c in s.chars() {
            *char_to_freq.entry(c).or_insert(0) += 1;
        }

        for c in t.chars() {
            let freq : &mut i32 = char_to_freq.entry(c).or_insert(0);
            *freq -= 1;

            if *freq < 0 {
                return false
            }
        }

        true
    }
}
