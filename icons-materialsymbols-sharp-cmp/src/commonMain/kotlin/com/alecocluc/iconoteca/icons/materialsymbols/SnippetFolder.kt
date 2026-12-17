package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SnippetFolder: ImageVector
    get() {
        if (_SnippetFolder != null) {
            return _SnippetFolder!!
        }
        _SnippetFolder = ImageVector.Builder(
            name = "SnippetFolder",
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
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(560f, 620f)
                lineTo(560f, 400f)
                lineTo(635f, 400f)
                lineTo(700f, 465f)
                lineTo(700f, 620f)
                lineTo(560f, 620f)
                close()
                moveTo(500f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 440f)
                lineTo(660f, 340f)
                lineTo(500f, 340f)
                lineTo(500f, 680f)
                close()
            }
        }.build()
        return _SnippetFolder!!
    }

@Suppress("ObjectPropertyName")
private var _SnippetFolder: ImageVector? = null
