package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineStartCircle: ImageVector
    get() {
        if (_LineStartCircle != null) {
            return _LineStartCircle!!
        }
        _LineStartCircle = ImageVector.Builder(
            name = "LineStartCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(447.5f, 607.5f)
                quadTo(500f, 555f, 500f, 480f)
                quadTo(500f, 405f, 447.5f, 352.5f)
                quadTo(395f, 300f, 320f, 300f)
                quadTo(245f, 300f, 192.5f, 352.5f)
                quadTo(140f, 405f, 140f, 480f)
                quadTo(140f, 555f, 192.5f, 607.5f)
                quadTo(245f, 660f, 320f, 660f)
                quadTo(395f, 660f, 447.5f, 607.5f)
                close()
                moveTo(320f, 720f)
                quadTo(220f, 720f, 150f, 650f)
                quadTo(80f, 580f, 80f, 480f)
                quadTo(80f, 380f, 150f, 310f)
                quadTo(220f, 240f, 320f, 240f)
                quadTo(412f, 240f, 479.5f, 300.5f)
                quadTo(547f, 361f, 558f, 450f)
                lineTo(850f, 450f)
                quadTo(863f, 450f, 871.5f, 458.5f)
                quadTo(880f, 467f, 880f, 480f)
                quadTo(880f, 493f, 871.5f, 501.5f)
                quadTo(863f, 510f, 850f, 510f)
                lineTo(558f, 510f)
                quadTo(547f, 599f, 479.5f, 659.5f)
                quadTo(412f, 720f, 320f, 720f)
                close()
                moveTo(320f, 480f)
                close()
            }
        }.build()
        return _LineStartCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartCircle: ImageVector? = null
