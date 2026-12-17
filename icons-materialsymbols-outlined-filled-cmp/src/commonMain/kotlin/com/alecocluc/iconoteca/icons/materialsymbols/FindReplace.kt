package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FindReplace: ImageVector
    get() {
        if (_FindReplace != null) {
            return _FindReplace!!
        }
        _FindReplace = ImageVector.Builder(
            name = "FindReplace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 388f)
                quadTo(181f, 288f, 259.5f, 224f)
                quadTo(338f, 160f, 440f, 160f)
                quadTo(505f, 160f, 561.5f, 190f)
                quadTo(618f, 220f, 660f, 271f)
                lineTo(660f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 388f)
                lineTo(492f, 388f)
                lineTo(492f, 328f)
                lineTo(626f, 328f)
                quadTo(594f, 280f, 545.5f, 250f)
                quadTo(497f, 220f, 440f, 220f)
                quadTo(363f, 220f, 302.5f, 266.5f)
                quadTo(242f, 313f, 225f, 388f)
                lineTo(164f, 388f)
                close()
                moveTo(797f, 840f)
                lineTo(613f, 656f)
                quadTo(576f, 687f, 532f, 703f)
                quadTo(488f, 719f, 440f, 719f)
                quadTo(375f, 719f, 317.5f, 692f)
                quadTo(260f, 665f, 220f, 614f)
                lineTo(220f, 720f)
                lineTo(160f, 720f)
                lineTo(160f, 492f)
                lineTo(388f, 492f)
                lineTo(388f, 552f)
                lineTo(249f, 552f)
                quadTo(282f, 600f, 332f, 629.5f)
                quadTo(382f, 659f, 440f, 659f)
                quadTo(515f, 659f, 573.5f, 612f)
                quadTo(632f, 565f, 651f, 492f)
                lineTo(712f, 492f)
                quadTo(707f, 526f, 692.5f, 556.5f)
                quadTo(678f, 587f, 656f, 613f)
                lineTo(840f, 797f)
                lineTo(797f, 840f)
                close()
            }
        }.build()
        return _FindReplace!!
    }

@Suppress("ObjectPropertyName")
private var _FindReplace: ImageVector? = null
