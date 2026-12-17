package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VariableRemove: ImageVector
    get() {
        if (_VariableRemove != null) {
            return _VariableRemove!!
        }
        _VariableRemove = ImageVector.Builder(
            name = "VariableRemove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 680f)
                quadTo(137f, 680f, 128.5f, 671.5f)
                quadTo(120f, 663f, 120f, 650f)
                lineTo(120f, 310f)
                quadTo(120f, 297f, 128.5f, 288.5f)
                quadTo(137f, 280f, 150f, 280f)
                lineTo(810f, 280f)
                quadTo(823f, 280f, 831.5f, 288.5f)
                quadTo(840f, 297f, 840f, 310f)
                lineTo(840f, 421f)
                quadTo(840f, 434f, 831.5f, 442.5f)
                quadTo(823f, 451f, 810f, 451f)
                quadTo(797f, 451f, 788.5f, 442.5f)
                quadTo(780f, 434f, 780f, 421f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                lineTo(581f, 620f)
                quadTo(594f, 620f, 602.5f, 628.5f)
                quadTo(611f, 637f, 611f, 650f)
                quadTo(611f, 663f, 602.5f, 671.5f)
                quadTo(594f, 680f, 581f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
                moveTo(798f, 680f)
                lineTo(734f, 744f)
                quadTo(725f, 753f, 713f, 753f)
                quadTo(701f, 753f, 692f, 744f)
                quadTo(683f, 735f, 683f, 723f)
                quadTo(683f, 711f, 692f, 702f)
                lineTo(756f, 638f)
                lineTo(692f, 574f)
                quadTo(683f, 565f, 683f, 553f)
                quadTo(683f, 541f, 692f, 532f)
                quadTo(701f, 523f, 713f, 523f)
                quadTo(725f, 523f, 734f, 532f)
                lineTo(798f, 596f)
                lineTo(862f, 532f)
                quadTo(871f, 523f, 883f, 523f)
                quadTo(895f, 523f, 904f, 532f)
                quadTo(913f, 541f, 913f, 553f)
                quadTo(913f, 565f, 904f, 574f)
                lineTo(840f, 638f)
                lineTo(904f, 702f)
                quadTo(913f, 711f, 913f, 723f)
                quadTo(913f, 735f, 904f, 744f)
                quadTo(895f, 753f, 883f, 753f)
                quadTo(871f, 753f, 862f, 744f)
                lineTo(798f, 680f)
                close()
            }
        }.build()
        return _VariableRemove!!
    }

@Suppress("ObjectPropertyName")
private var _VariableRemove: ImageVector? = null
