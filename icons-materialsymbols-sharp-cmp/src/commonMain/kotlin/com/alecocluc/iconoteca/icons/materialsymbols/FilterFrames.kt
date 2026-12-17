package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FilterFrames: ImageVector
    get() {
        if (_FilterFrames != null) {
            return _FilterFrames!!
        }
        _FilterFrames = ImageVector.Builder(
            name = "FilterFrames",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 160f)
                lineTo(320f, 160f)
                lineTo(480f, 0f)
                lineTo(640f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 820f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 320f)
                lineTo(720f, 320f)
                lineTo(720f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(300f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 380f)
                lineTo(300f, 380f)
                lineTo(300f, 660f)
                close()
                moveTo(480f, 521f)
                close()
            }
        }.build()
        return _FilterFrames!!
    }

@Suppress("ObjectPropertyName")
private var _FilterFrames: ImageVector? = null
