package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NextWeek: ImageVector
    get() {
        if (_NextWeek != null) {
            return _NextWeek!!
        }
        _NextWeek = ImageVector.Builder(
            name = "NextWeek",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
                moveTo(426f, 686f)
                lineTo(572f, 540f)
                lineTo(425f, 393f)
                lineTo(397f, 421f)
                lineTo(516f, 540f)
                lineTo(398f, 658f)
                lineTo(426f, 686f)
                close()
            }
        }.build()
        return _NextWeek!!
    }

@Suppress("ObjectPropertyName")
private var _NextWeek: ImageVector? = null
