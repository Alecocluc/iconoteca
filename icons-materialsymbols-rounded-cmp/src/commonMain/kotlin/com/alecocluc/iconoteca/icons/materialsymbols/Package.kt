package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Package: ImageVector
    get() {
        if (_Package != null) {
            return _Package!!
        }
        _Package = ImageVector.Builder(
            name = "Package",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 412f)
                lineTo(460f, 372f)
                quadTo(469.51f, 367f, 479.76f, 367f)
                quadTo(490f, 367f, 500f, 372f)
                lineTo(580f, 412f)
                lineTo(580f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 412f)
                close()
                moveTo(320f, 680f)
                quadTo(303f, 680f, 291.5f, 668.5f)
                quadTo(280f, 657f, 280f, 640f)
                quadTo(280f, 623f, 291.5f, 611.5f)
                quadTo(303f, 600f, 320f, 600f)
                lineTo(440f, 600f)
                quadTo(457f, 600f, 468.5f, 611.5f)
                quadTo(480f, 623f, 480f, 640f)
                quadTo(480f, 657f, 468.5f, 668.5f)
                quadTo(457f, 680f, 440f, 680f)
                lineTo(320f, 680f)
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
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(640f, 180f)
                lineTo(640f, 460f)
                quadTo(640f, 477.5f, 626f, 486.25f)
                quadTo(612f, 495f, 597f, 487f)
                lineTo(480f, 429f)
                lineTo(363f, 487f)
                quadTo(348f, 495f, 334f, 486.25f)
                quadTo(320f, 477.5f, 320f, 460f)
                lineTo(320f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
