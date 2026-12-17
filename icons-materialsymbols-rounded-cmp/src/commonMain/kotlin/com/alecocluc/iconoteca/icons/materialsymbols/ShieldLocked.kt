package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShieldLocked: ImageVector
    get() {
        if (_ShieldLocked != null) {
            return _ShieldLocked!!
        }
        _ShieldLocked = ImageVector.Builder(
            name = "ShieldLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 435f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 452f, 790.5f, 459.5f)
                quadTo(781f, 467f, 770f, 467f)
                quadTo(757f, 467f, 748.5f, 459f)
                quadTo(740f, 451f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                quadTo(497f, 811f, 516.5f, 801.5f)
                quadTo(536f, 792f, 551f, 783f)
                quadTo(562f, 777f, 574.5f, 780.5f)
                quadTo(587f, 784f, 593f, 795f)
                quadTo(599f, 806f, 595.5f, 818f)
                quadTo(592f, 830f, 581f, 836f)
                quadTo(565f, 845f, 545f, 854f)
                quadTo(525f, 863f, 508f, 870f)
                quadTo(503f, 872f, 498f, 873f)
                quadTo(493f, 874f, 488f, 874f)
                quadTo(483f, 874f, 478.5f, 873f)
                quadTo(474f, 872f, 469f, 870f)
                quadTo(330f, 823f, 248f, 701.5f)
                quadTo(166f, 580f, 160f, 435f)
                close()
                moveTo(675f, 880f)
                quadTo(660f, 880f, 646.5f, 866.5f)
                quadTo(633f, 853f, 633f, 838f)
                lineTo(633f, 716f)
                quadTo(633f, 701f, 646.5f, 687.5f)
                quadTo(660f, 674f, 675f, 674f)
                lineTo(675f, 634f)
                quadTo(675f, 598f, 698.5f, 573f)
                quadTo(722f, 548f, 757f, 548f)
                quadTo(792f, 548f, 815f, 573f)
                quadTo(838f, 598f, 838f, 634f)
                lineTo(838f, 674f)
                lineTo(839f, 674f)
                quadTo(853f, 674f, 866.5f, 687.5f)
                quadTo(880f, 701f, 880f, 716f)
                lineTo(880f, 838f)
                quadTo(880f, 853f, 866.5f, 866.5f)
                quadTo(853f, 880f, 839f, 880f)
                lineTo(675f, 880f)
                close()
                moveTo(715f, 674f)
                lineTo(799f, 674f)
                lineTo(799f, 634f)
                quadTo(799f, 614f, 787.5f, 601f)
                quadTo(776f, 588f, 757f, 588f)
                quadTo(737f, 588f, 726f, 601f)
                quadTo(715f, 614f, 715f, 634f)
                lineTo(715f, 674f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ShieldLocked!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLocked: ImageVector? = null
