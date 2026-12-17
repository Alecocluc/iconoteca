package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Serif: ImageVector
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
                moveTo(280f, 707f)
                lineTo(254f, 707f)
                lineTo(248f, 714f)
                quadTo(248f, 716f, 254f, 720f)
                lineTo(356f, 720f)
                lineTo(362f, 714f)
                quadTo(362f, 711f, 360.5f, 709f)
                quadTo(359f, 707f, 356f, 707f)
                lineTo(301f, 707f)
                lineTo(352f, 560f)
                lineTo(505f, 560f)
                lineTo(556f, 707f)
                lineTo(504f, 707f)
                lineTo(498f, 714f)
                quadTo(498f, 716f, 504f, 720f)
                lineTo(706f, 720f)
                lineTo(712f, 714f)
                quadTo(712f, 711f, 710.5f, 709f)
                quadTo(709f, 707f, 706f, 707f)
                lineTo(681f, 707f)
                lineTo(517f, 260f)
                quadTo(514f, 251f, 506f, 245.5f)
                quadTo(498f, 240f, 488.4f, 240f)
                lineTo(465.6f, 240f)
                quadTo(456f, 240f, 447.5f, 246f)
                quadTo(439f, 252f, 436f, 261f)
                lineTo(280f, 707f)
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
