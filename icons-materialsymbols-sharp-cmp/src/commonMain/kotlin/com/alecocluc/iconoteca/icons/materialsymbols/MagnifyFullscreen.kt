package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MagnifyFullscreen: ImageVector
    get() {
        if (_MagnifyFullscreen != null) {
            return _MagnifyFullscreen!!
        }
        _MagnifyFullscreen = ImageVector.Builder(
            name = "MagnifyFullscreen",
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
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(570f, 560f)
                lineTo(630f, 560f)
                lineTo(630f, 470f)
                lineTo(720f, 470f)
                lineTo(720f, 410f)
                lineTo(630f, 410f)
                lineTo(630f, 320f)
                lineTo(570f, 320f)
                lineTo(570f, 410f)
                lineTo(480f, 410f)
                lineTo(480f, 470f)
                lineTo(570f, 470f)
                lineTo(570f, 560f)
                close()
            }
        }.build()
        return _MagnifyFullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyFullscreen: ImageVector? = null
