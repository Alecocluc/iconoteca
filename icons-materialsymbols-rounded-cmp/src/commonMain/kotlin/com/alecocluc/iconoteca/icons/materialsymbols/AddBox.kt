package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddBox: ImageVector
    get() {
        if (_AddBox != null) {
            return _AddBox!!
        }
        _AddBox = ImageVector.Builder(
            name = "AddBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 510f)
                lineTo(450f, 650f)
                quadTo(450f, 662.75f, 458.68f, 671.37f)
                quadTo(467.35f, 680f, 480.18f, 680f)
                quadTo(493f, 680f, 501.5f, 671.37f)
                quadTo(510f, 662.75f, 510f, 650f)
                lineTo(510f, 510f)
                lineTo(650f, 510f)
                quadTo(662.75f, 510f, 671.38f, 501.32f)
                quadTo(680f, 492.65f, 680f, 479.82f)
                quadTo(680f, 467f, 671.38f, 458.5f)
                quadTo(662.75f, 450f, 650f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 310f)
                quadTo(510f, 297.25f, 501.32f, 288.62f)
                quadTo(492.65f, 280f, 479.82f, 280f)
                quadTo(467f, 280f, 458.5f, 288.62f)
                quadTo(450f, 297.25f, 450f, 310f)
                lineTo(450f, 450f)
                lineTo(310f, 450f)
                quadTo(297.25f, 450f, 288.63f, 458.68f)
                quadTo(280f, 467.35f, 280f, 480.18f)
                quadTo(280f, 493f, 288.63f, 501.5f)
                quadTo(297.25f, 510f, 310f, 510f)
                lineTo(450f, 510f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _AddBox!!
    }

@Suppress("ObjectPropertyName")
private var _AddBox: ImageVector? = null
