package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Edit: ImageVector
    get() {
        if (_Edit != null) {
            return _Edit!!
        }
        _Edit = ImageVector.Builder(
            name = "Edit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(224f, 780f)
                lineTo(696f, 309f)
                lineTo(652f, 265f)
                lineTo(180f, 736f)
                lineTo(180f, 780f)
                close()
                moveTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                lineTo(120f, 737f)
                quadTo(120f, 725f, 125f, 713.5f)
                quadTo(130f, 702f, 138f, 694f)
                lineTo(695f, 138f)
                quadTo(703f, 130f, 714f, 125.5f)
                quadTo(725f, 121f, 737f, 121f)
                quadTo(748f, 121f, 759f, 125.5f)
                quadTo(770f, 130f, 779f, 138f)
                lineTo(823f, 182f)
                quadTo(832f, 191f, 836f, 202f)
                quadTo(840f, 213f, 840f, 224f)
                quadTo(840f, 235f, 835.5f, 246.5f)
                quadTo(831f, 258f, 823f, 266f)
                lineTo(266f, 822f)
                quadTo(258f, 830f, 246.5f, 835f)
                quadTo(235f, 840f, 223f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(779f, 223f)
                lineTo(738f, 182f)
                lineTo(779f, 223f)
                close()
                moveTo(674f, 287f)
                lineTo(652f, 265f)
                lineTo(696f, 309f)
                lineTo(674f, 287f)
                close()
            }
        }.build()
        return _Edit!!
    }

@Suppress("ObjectPropertyName")
private var _Edit: ImageVector? = null
