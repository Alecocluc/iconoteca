package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FilterFrames: ImageVector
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
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820.05f)
                lineTo(80f, 220.88f)
                quadTo(80f, 196.93f, 98f, 178.97f)
                quadTo(116f, 161f, 140f, 161f)
                lineTo(320f, 161f)
                lineTo(480f, 0f)
                lineTo(640f, 160.67f)
                lineTo(820f, 160.67f)
                quadTo(844f, 160.67f, 862f, 178.76f)
                quadTo(880f, 196.86f, 880f, 221f)
                lineTo(880f, 820.06f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 221f)
                lineTo(140f, 221f)
                lineTo(140f, 820f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 321f)
                lineTo(720f, 321f)
                lineTo(720f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _FilterFrames!!
    }

@Suppress("ObjectPropertyName")
private var _FilterFrames: ImageVector? = null
