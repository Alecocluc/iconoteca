package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Terminal: ImageVector
    get() {
        if (_Terminal != null) {
            return _Terminal!!
        }
        _Terminal = ImageVector.Builder(
            name = "Terminal",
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
                lineTo(820f, 740f)
                lineTo(820f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(300f, 668f)
                lineTo(258f, 626f)
                lineTo(361f, 522f)
                lineTo(257f, 418f)
                lineTo(300f, 376f)
                lineTo(446f, 522f)
                lineTo(300f, 668f)
                close()
                moveTo(490f, 672f)
                lineTo(490f, 612f)
                lineTo(710f, 612f)
                lineTo(710f, 672f)
                lineTo(490f, 672f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
