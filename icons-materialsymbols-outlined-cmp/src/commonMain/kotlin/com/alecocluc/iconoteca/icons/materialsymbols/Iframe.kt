package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Iframe: ImageVector
    get() {
        if (_Iframe != null) {
            return _Iframe!!
        }
        _Iframe = ImageVector.Builder(
            name = "Iframe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(460f, 540f)
                lineTo(660f, 540f)
                lineTo(660f, 460f)
                lineTo(460f, 460f)
                lineTo(460f, 540f)
                close()
                moveTo(400f, 600f)
                lineTo(400f, 400f)
                lineTo(720f, 400f)
                lineTo(720f, 600f)
                lineTo(400f, 600f)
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
                lineTo(820f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Iframe!!
    }

@Suppress("ObjectPropertyName")
private var _Iframe: ImageVector? = null
