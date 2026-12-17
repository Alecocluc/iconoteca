package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OpenInBrowser: ImageVector
    get() {
        if (_OpenInBrowser != null) {
            return _OpenInBrowser!!
        }
        _OpenInBrowser = ImageVector.Builder(
            name = "OpenInBrowser",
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
                lineTo(570f, 840f)
                lineTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 240f)
                lineTo(180f, 240f)
                lineTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 556f)
                lineTo(367f, 639f)
                lineTo(324f, 596f)
                lineTo(480f, 440f)
                lineTo(636f, 596f)
                lineTo(593f, 639f)
                lineTo(510f, 556f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _OpenInBrowser!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInBrowser: ImageVector? = null
