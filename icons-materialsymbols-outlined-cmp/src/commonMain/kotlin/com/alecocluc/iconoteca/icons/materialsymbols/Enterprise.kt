package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Enterprise: ImageVector
    get() {
        if (_Enterprise != null) {
            return _Enterprise!!
        }
        _Enterprise = ImageVector.Builder(
            name = "Enterprise",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 615f)
                quadTo(511f, 615f, 533f, 593.5f)
                quadTo(555f, 572f, 555f, 540f)
                quadTo(555f, 508f, 533f, 486.5f)
                quadTo(511f, 465f, 479.5f, 465f)
                quadTo(448f, 465f, 426.5f, 487.04f)
                quadTo(405f, 509.09f, 405f, 540.04f)
                quadTo(405f, 571f, 426.74f, 593f)
                quadTo(448.48f, 615f, 479f, 615f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 116f, 338f, 98f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98f)
                quadTo(640f, 116f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(140f, 780f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _Enterprise!!
    }

@Suppress("ObjectPropertyName")
private var _Enterprise: ImageVector? = null
