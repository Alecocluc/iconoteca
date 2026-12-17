package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TextAd: ImageVector
    get() {
        if (_TextAd != null) {
            return _TextAd!!
        }
        _TextAd = ImageVector.Builder(
            name = "TextAd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 670f)
                lineTo(750f, 670f)
                lineTo(750f, 610f)
                lineTo(210f, 610f)
                lineTo(210f, 670f)
                close()
                moveTo(210f, 510f)
                lineTo(750f, 510f)
                lineTo(750f, 450f)
                lineTo(210f, 450f)
                lineTo(210f, 510f)
                close()
                moveTo(210f, 350f)
                lineTo(588f, 350f)
                lineTo(588f, 290f)
                lineTo(210f, 290f)
                lineTo(210f, 350f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
            }
        }.build()
        return _TextAd!!
    }

@Suppress("ObjectPropertyName")
private var _TextAd: ImageVector? = null
