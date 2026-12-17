package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatteryProfile: ImageVector
    get() {
        if (_BatteryProfile != null) {
            return _BatteryProfile!!
        }
        _BatteryProfile = ImageVector.Builder(
            name = "BatteryProfile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 820f)
                close()
                moveTo(310f, 880f)
                quadTo(297f, 880f, 288.5f, 871.5f)
                quadTo(280f, 863f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161f, 288.5f, 152.5f)
                quadTo(297f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 426f)
                quadTo(664f, 426f, 649f, 428f)
                quadTo(634f, 430f, 620f, 434f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(469f, 820f)
                quadTo(480f, 837f, 493f, 852f)
                quadTo(506f, 867f, 522f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(655f, 880f)
                lineTo(650f, 832f)
                quadTo(630f, 826f, 609f, 814.5f)
                quadTo(588f, 803f, 575f, 789f)
                lineTo(533f, 809f)
                lineTo(498f, 755f)
                lineTo(536f, 725f)
                quadTo(531f, 702f, 531f, 683.5f)
                quadTo(531f, 665f, 536f, 642f)
                lineTo(498f, 612f)
                lineTo(533f, 557f)
                lineTo(575f, 577f)
                quadTo(588f, 565f, 609f, 553f)
                quadTo(630f, 541f, 650f, 535f)
                lineTo(655f, 486f)
                lineTo(715f, 486f)
                lineTo(721f, 535f)
                quadTo(741f, 541f, 762f, 553f)
                quadTo(783f, 565f, 796f, 577f)
                lineTo(838f, 557f)
                lineTo(873f, 612f)
                lineTo(835f, 642f)
                quadTo(840f, 665f, 840f, 683.5f)
                quadTo(840f, 702f, 835f, 725f)
                lineTo(873f, 755f)
                lineTo(838f, 809f)
                lineTo(796f, 789f)
                quadTo(783f, 803f, 762f, 814.5f)
                quadTo(741f, 826f, 721f, 832f)
                lineTo(715f, 880f)
                lineTo(655f, 880f)
                close()
                moveTo(685f, 785f)
                quadTo(729f, 785f, 758f, 756f)
                quadTo(787f, 727f, 787f, 683f)
                quadTo(787f, 639f, 758f, 610f)
                quadTo(729f, 581f, 685f, 581f)
                quadTo(641f, 581f, 612f, 610f)
                quadTo(583f, 639f, 583f, 683f)
                quadTo(583f, 727f, 612f, 756f)
                quadTo(641f, 785f, 685f, 785f)
                close()
            }
        }.build()
        return _BatteryProfile!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryProfile: ImageVector? = null
