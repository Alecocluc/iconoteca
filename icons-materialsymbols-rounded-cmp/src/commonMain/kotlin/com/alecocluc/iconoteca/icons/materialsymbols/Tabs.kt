package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Tabs: ImageVector
    get() {
        if (_Tabs != null) {
            return _Tabs!!
        }
        _Tabs = ImageVector.Builder(
            name = "Tabs",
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
                lineTo(780f, 467f)
                lineTo(180f, 467f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 407f)
                lineTo(780f, 407f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 407f)
                close()
                moveTo(720f, 270f)
                quadTo(732.75f, 270f, 741.38f, 261.32f)
                quadTo(750f, 252.65f, 750f, 239.82f)
                quadTo(750f, 227f, 741.38f, 218.5f)
                quadTo(732.75f, 210f, 720f, 210f)
                lineTo(591f, 210f)
                quadTo(578.25f, 210f, 569.63f, 218.68f)
                quadTo(561f, 227.35f, 561f, 240.18f)
                quadTo(561f, 253f, 569.63f, 261.5f)
                quadTo(578.25f, 270f, 591f, 270f)
                lineTo(720f, 270f)
                close()
                moveTo(180f, 407f)
                lineTo(180f, 180f)
                lineTo(180f, 407f)
                close()
            }
        }.build()
        return _Tabs!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs: ImageVector? = null
