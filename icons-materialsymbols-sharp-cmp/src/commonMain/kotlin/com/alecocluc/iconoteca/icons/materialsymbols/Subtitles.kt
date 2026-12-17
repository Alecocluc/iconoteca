package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Subtitles: ImageVector
    get() {
        if (_Subtitles != null) {
            return _Subtitles!!
        }
        _Subtitles = ImageVector.Builder(
            name = "Subtitles",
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
                moveTo(240f, 610f)
                lineTo(600f, 610f)
                lineTo(600f, 550f)
                lineTo(240f, 550f)
                lineTo(240f, 610f)
                close()
                moveTo(660f, 610f)
                lineTo(720f, 610f)
                lineTo(720f, 550f)
                lineTo(660f, 550f)
                lineTo(660f, 610f)
                close()
                moveTo(240f, 490f)
                lineTo(300f, 490f)
                lineTo(300f, 430f)
                lineTo(240f, 430f)
                lineTo(240f, 490f)
                close()
                moveTo(360f, 490f)
                lineTo(720f, 490f)
                lineTo(720f, 430f)
                lineTo(360f, 430f)
                lineTo(360f, 490f)
                close()
            }
        }.build()
        return _Subtitles!!
    }

@Suppress("ObjectPropertyName")
private var _Subtitles: ImageVector? = null
