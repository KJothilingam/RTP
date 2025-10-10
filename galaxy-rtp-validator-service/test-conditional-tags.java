import com.finzly.galaxy.rtp.generator.TagRegistry;
import com.finzly.galaxy.rtp.generator.tags.UltmtDbtrTag;

public class TestConditionalTags {
    public static void main(String[] args) {
        TagRegistry registry = new TagRegistry();
        
        System.out.println("Total tags: " + registry.getTagCount());
        System.out.println("Mandatory tags: " + registry.getMandatoryTags().size());
        System.out.println("Optional tags: " + registry.getOptionalTags().size());
        System.out.println("Conditional tags: " + registry.getConditionalTags().size());
        
        System.out.println("\nConditional tag names:");
        registry.getConditionalTags().forEach(tag -> 
            System.out.println("- " + tag.getName() + " (" + tag.getOccurrence() + ")")
        );
    }
}


