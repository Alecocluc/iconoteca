package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Toast: ImageVector
    get() {
        if (_Toast != null) {
            return _Toast!!
        }
        _Toast = ImageVector.Builder(
            name = "Toast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 720f)
                lineTo(690f, 720f)
                quadTo(702.75f, 720f, 711.38f, 711.32f)
                quadTo(720f, 702.65f, 720f, 689.82f)
                quadTo(720f, 677f, 711.38f, 668.5f)
                quadTo(702.75f, 660f, 690f, 660f)
                lineTo(270f, 660f)
                quadTo(257.25f, 660f, 248.63f, 668.68f)
                quadTo(240f, 677.35f, 240f, 690.18f)
                quadTo(240f, 703f, 248.63f, 711.5f)
                quadTo(257.25f, 720f, 270f, 720f)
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
        return _Toast!!
    }

@Suppress("ObjectPropertyName")
private var _Toast: ImageVector? = null
