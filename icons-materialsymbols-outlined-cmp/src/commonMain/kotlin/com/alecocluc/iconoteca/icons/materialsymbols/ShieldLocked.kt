package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldLocked: ImageVector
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
                moveTo(480f, 480f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 450f, 799.5f, 463f)
                quadTo(799f, 476f, 797f, 489f)
                quadTo(792f, 489f, 788.5f, 488.5f)
                quadTo(785f, 488f, 780f, 488f)
                quadTo(769f, 488f, 758f, 489.5f)
                quadTo(747f, 491f, 736f, 493f)
                quadTo(738f, 479f, 739f, 465f)
                quadTo(740f, 451f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                quadTo(507f, 808f, 532.5f, 794f)
                quadTo(558f, 780f, 581f, 763f)
                lineTo(581f, 836f)
                quadTo(558f, 850f, 532.5f, 861f)
                quadTo(507f, 872f, 480f, 879f)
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
            }
        }.build()
        return _ShieldLocked!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLocked: ImageVector? = null
