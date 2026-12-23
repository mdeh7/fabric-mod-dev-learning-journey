package com.mdevlearning.entities;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

// This is the class for the custom entity
// The attributes set things such as health, tempt range, movement speed, etc
public class MiniGolemEntity extends PathfinderMob {
    public MiniGolemEntity(Level world) {
        this(MyModJourneyEntityTypes.MINI_GOLEM, world);
    }

    public MiniGolemEntity(EntityType<? extends MiniGolemEntity> entityType, Level world) {
        super(entityType, world);
    }

    public static AttributeSupplier.Builder createMiniGolemAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 5)
                .add(Attributes.TEMPT_RANGE, 10)
                .add(Attributes.MOVEMENT_SPEED, 0.3);
    }

    /* Goals are a system that handle an entity's objective/aim
    They provide an entity with a defined set of behaviour */
    // Goals with a lower value are prioritised over goals with a higher value
    // You add goals to an entity by creating a registerGoals method in the entity class that defines the goals
    @Override
    protected void registerGoals() {
        // TemptGoal: Entity is attracted towards a player holding the item
        this.goalSelector.addGoal(0, new TemptGoal(this, 1, Ingredient.of(Items.WHEAT), false));
        // RandomStrollGoal: Walks/wanders around the world
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1));
        // TODO - Add comment explaining the line of code below
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Cow.class, 4));
        // RandomLookAroundGoal: Look in random directions
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }
}
