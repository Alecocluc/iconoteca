package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineEndCircle: ImageVector
    get() {
        if (_LineEndCircle != null) {
            return _LineEndCircle!!
        }
        _LineEndCircle = ImageVector.Builder(
            name = "LineEndCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(767.5f, 607.5f)
                quadTo(820f, 555f, 820f, 480f)
                quadTo(820f, 405f, 767.5f, 352.5f)
                quadTo(715f, 300f, 640f, 300f)
                quadTo(565f, 300f, 512.5f, 352.5f)
                quadTo(460f, 405f, 460f, 480f)
                quadTo(460f, 555f, 512.5f, 607.5f)
                quadTo(565f, 660f, 640f, 660f)
                quadTo(715f, 660f, 767.5f, 607.5f)
                close()
                moveTo(640f, 720f)
                quadTo(548f, 720f, 480.5f, 659.5f)
                quadTo(413f, 599f, 402f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(402f, 450f)
                quadTo(413f, 361f, 480.5f, 300.5f)
                quadTo(548f, 240f, 640f, 240f)
                quadTo(740f, 240f, 810f, 310f)
                quadTo(880f, 380f, 880f, 480f)
                quadTo(880f, 580f, 810f, 650f)
                quadTo(740f, 720f, 640f, 720f)
                close()
                moveTo(640f, 480f)
                close()
            }
        }.build()
        return _LineEndCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndCircle: ImageVector? = null
