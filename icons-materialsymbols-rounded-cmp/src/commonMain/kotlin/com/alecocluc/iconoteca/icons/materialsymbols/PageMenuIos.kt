package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PageMenuIos: ImageVector
    get() {
        if (_PageMenuIos != null) {
            return _PageMenuIos!!
        }
        _PageMenuIos = ImageVector.Builder(
            name = "PageMenuIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(563f, 780f)
                quadTo(575.75f, 780f, 584.38f, 788.68f)
                quadTo(593f, 797.35f, 593f, 810.18f)
                quadTo(593f, 823f, 584.38f, 831.5f)
                quadTo(575.75f, 840f, 563f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.32f)
                quadTo(120f, 662.65f, 120f, 649.82f)
                quadTo(120f, 637f, 128.63f, 628.5f)
                quadTo(137.25f, 620f, 150f, 620f)
                lineTo(810f, 620f)
                quadTo(822.75f, 620f, 831.38f, 628.68f)
                quadTo(840f, 637.35f, 840f, 650.18f)
                quadTo(840f, 663f, 831.38f, 671.5f)
                quadTo(822.75f, 680f, 810f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(180f, 520f)
                quadTo(156f, 520f, 138f, 502f)
                quadTo(120f, 484f, 120f, 460f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 460f)
                quadTo(840f, 484f, 822f, 502f)
                quadTo(804f, 520f, 780f, 520f)
                lineTo(180f, 520f)
                close()
                moveTo(180f, 460f)
                lineTo(780f, 460f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 460f)
                close()
                moveTo(180f, 460f)
                lineTo(180f, 180f)
                lineTo(180f, 460f)
                close()
            }
        }.build()
        return _PageMenuIos!!
    }

@Suppress("ObjectPropertyName")
private var _PageMenuIos: ImageVector? = null
