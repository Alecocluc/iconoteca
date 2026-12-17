package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OpenInNew: ImageVector
    get() {
        if (_OpenInNew != null) {
            return _OpenInNew!!
        }
        _OpenInNew = ImageVector.Builder(
            name = "OpenInNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(459f, 120f)
                lineTo(459f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 501f)
                lineTo(840f, 501f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(382f, 621f)
                lineTo(340f, 578f)
                lineTo(738f, 180f)
                lineTo(519f, 180f)
                lineTo(519f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 441f)
                lineTo(780f, 441f)
                lineTo(780f, 223f)
                lineTo(382f, 621f)
                close()
            }
        }.build()
        return _OpenInNew!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNew: ImageVector? = null
