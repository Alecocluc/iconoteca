package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FloatLandscape2: ImageVector
    get() {
        if (_FloatLandscape2 != null) {
            return _FloatLandscape2!!
        }
        _FloatLandscape2 = ImageVector.Builder(
            name = "FloatLandscape2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 550f)
                lineTo(730f, 550f)
                quadTo(742.75f, 550f, 751.38f, 541.37f)
                quadTo(760f, 532.75f, 760f, 520f)
                lineTo(760f, 310f)
                quadTo(760f, 297.25f, 751.38f, 288.62f)
                quadTo(742.75f, 280f, 730f, 280f)
                lineTo(560f, 280f)
                quadTo(547.25f, 280f, 538.63f, 288.62f)
                quadTo(530f, 297.25f, 530f, 310f)
                lineTo(530f, 520f)
                quadTo(530f, 532.75f, 538.63f, 541.37f)
                quadTo(547.25f, 550f, 560f, 550f)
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
        return _FloatLandscape2!!
    }

@Suppress("ObjectPropertyName")
private var _FloatLandscape2: ImageVector? = null
