package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ChromeReaderMode: ImageVector
    get() {
        if (_ChromeReaderMode != null) {
            return _ChromeReaderMode!!
        }
        _ChromeReaderMode = ImageVector.Builder(
            name = "ChromeReaderMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(510f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 740f)
                close()
                moveTo(554f, 384f)
                lineTo(777f, 384f)
                lineTo(777f, 334f)
                lineTo(554f, 334f)
                lineTo(554f, 384f)
                close()
                moveTo(554f, 493f)
                lineTo(777f, 493f)
                lineTo(777f, 443f)
                lineTo(554f, 443f)
                lineTo(554f, 493f)
                close()
                moveTo(554f, 602f)
                lineTo(777f, 602f)
                lineTo(777f, 552f)
                lineTo(554f, 552f)
                lineTo(554f, 602f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _ChromeReaderMode!!
    }

@Suppress("ObjectPropertyName")
private var _ChromeReaderMode: ImageVector? = null
