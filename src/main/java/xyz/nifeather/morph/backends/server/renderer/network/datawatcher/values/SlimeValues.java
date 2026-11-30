package xyz.nifeather.morph.backends.server.renderer.network.datawatcher.values;

import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import xyz.nifeather.morph.backends.server.renderer.network.datawatcher.values.basetypes.AgeableMobValues;

// 26.2: vanilla 把 Slime/MagmaCube 的父類別從 Mob 換成 AgeableMob（AbstractCubeMob extends AgeableMob），
// 因此 SIZE 的 datawatcher index 從 16 變成 18（Mob flags 15、baby 16、age_locked 17、size 18）。
// 若仍繼承 MobValues，會送出 index=16 的 Integer，26.2 客戶端該格是 Boolean → 附近玩家直接斷線。
public class SlimeValues extends AgeableMobValues
{
    public final SingleValue<Integer> SIZE = createSingle("slimemagma_size", 1, EntityDataTypes.INT);

    public SlimeValues()
    {
        super();

        registerSingle(SIZE);
    }
}
