package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PageFooter: ImageVector
    get() {
        if (_PageFooter != null) {
            return _PageFooter!!
        }
        _PageFooter = ImageVector.Builder(
            name = "PageFooter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(810f, 840f)
                lineTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                close()
                moveTo(180f, 680f)
                quadTo(156f, 680f, 138f, 662f)
                quadTo(120f, 644f, 120f, 620f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 620f)
                quadTo(840f, 644f, 822f, 662f)
                quadTo(804f, 680f, 780f, 680f)
                lineTo(180f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                close()
            }
        }.build()
        return _PageFooter!!
    }

@Suppress("ObjectPropertyName")
private var _PageFooter: ImageVector? = null
