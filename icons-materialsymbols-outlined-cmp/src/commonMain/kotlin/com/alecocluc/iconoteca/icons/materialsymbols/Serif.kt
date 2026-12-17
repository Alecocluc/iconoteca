package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Serif: ImageVector
    get() {
        if (_Serif != null) {
            return _Serif!!
        }
        _Serif = ImageVector.Builder(
            name = "Serif",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 720f)
                lineTo(362f, 720f)
                lineTo(362f, 707f)
                lineTo(301f, 707f)
                lineTo(352f, 560f)
                lineTo(505f, 560f)
                lineTo(556f, 707f)
                lineTo(498f, 707f)
                lineTo(498f, 720f)
                lineTo(712f, 720f)
                lineTo(712f, 707f)
                lineTo(681f, 707f)
                lineTo(509f, 240f)
                lineTo(444f, 240f)
                lineTo(280f, 707f)
                lineTo(248f, 707f)
                lineTo(248f, 720f)
                close()
                moveTo(357f, 545f)
                lineTo(428f, 340f)
                lineTo(500f, 545f)
                lineTo(357f, 545f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _Serif!!
    }

@Suppress("ObjectPropertyName")
private var _Serif: ImageVector? = null
