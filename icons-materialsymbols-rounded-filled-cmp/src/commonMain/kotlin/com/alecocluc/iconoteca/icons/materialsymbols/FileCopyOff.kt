package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FileCopyOff: ImageVector
    get() {
        if (_FileCopyOff != null) {
            return _FileCopyOff!!
        }
        _FileCopyOff = ImageVector.Builder(
            name = "FileCopyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(789f, 708f)
                lineTo(209f, 128f)
                quadTo(204f, 123f, 202f, 118f)
                quadTo(200f, 113f, 200f, 107f)
                lineTo(200f, 100f)
                quadTo(200f, 75f, 217.5f, 57.5f)
                quadTo(235f, 40f, 260f, 40f)
                lineTo(583f, 40f)
                quadTo(595f, 40f, 606.5f, 45f)
                quadTo(618f, 50f, 626f, 58f)
                lineTo(822f, 254f)
                quadTo(830f, 262f, 835f, 273.5f)
                quadTo(840f, 285f, 840f, 297f)
                lineTo(840f, 687f)
                quadTo(840f, 707f, 821.5f, 714.5f)
                quadTo(803f, 722f, 789f, 708f)
                close()
                moveTo(856f, 898f)
                quadTo(847f, 907f, 834.5f, 907f)
                quadTo(822f, 907f, 813f, 898f)
                lineTo(714f, 800f)
                lineTo(260f, 800f)
                quadTo(236f, 800f, 218f, 782f)
                quadTo(200f, 764f, 200f, 740f)
                lineTo(200f, 286f)
                lineTo(62f, 148f)
                quadTo(53f, 139f, 53f, 126.5f)
                quadTo(53f, 114f, 62f, 105f)
                quadTo(71f, 96f, 83.5f, 96f)
                quadTo(96f, 96f, 105f, 105f)
                lineTo(856f, 856f)
                quadTo(865f, 865f, 865f, 877f)
                quadTo(865f, 889f, 856f, 898f)
                close()
                moveTo(623f, 298f)
                lineTo(800f, 298f)
                lineTo(578f, 80f)
                lineTo(800f, 298f)
                lineTo(578f, 80f)
                lineTo(578f, 253f)
                quadTo(578f, 272f, 591f, 285f)
                quadTo(604f, 298f, 623f, 298f)
                close()
                moveTo(140f, 920f)
                quadTo(116f, 920f, 98f, 902f)
                quadTo(80f, 884f, 80f, 860f)
                lineTo(80f, 311f)
                quadTo(80f, 298f, 88.5f, 289.5f)
                quadTo(97f, 281f, 110f, 281f)
                quadTo(123f, 281f, 131.5f, 289.5f)
                quadTo(140f, 298f, 140f, 311f)
                lineTo(140f, 860f)
                lineTo(648f, 860f)
                quadTo(661f, 860f, 669.5f, 868.5f)
                quadTo(678f, 877f, 678f, 890f)
                quadTo(678f, 903f, 669.5f, 911.5f)
                quadTo(661f, 920f, 648f, 920f)
                lineTo(140f, 920f)
                close()
            }
        }.build()
        return _FileCopyOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileCopyOff: ImageVector? = null
