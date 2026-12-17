package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FontDownload: ImageVector
    get() {
        if (_FontDownload != null) {
            return _FontDownload!!
        }
        _FontDownload = ImageVector.Builder(
            name = "FontDownload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 596f)
                lineTo(584.92f, 596f)
                lineTo(623f, 700f)
                quadTo(626f, 708.8f, 633.5f, 714.4f)
                quadTo(641f, 720f, 651.13f, 720f)
                quadTo(668f, 720f, 677f, 706.5f)
                quadTo(686f, 693f, 680f, 678f)
                lineTo(519f, 259f)
                quadTo(516f, 250f, 508.26f, 245f)
                quadTo(500.52f, 240f, 491.23f, 240f)
                lineTo(468f, 240f)
                quadTo(458f, 240f, 450.5f, 245.5f)
                quadTo(443f, 251f, 440f, 260f)
                lineTo(280f, 678f)
                quadTo(274f, 693f, 283f, 706.5f)
                quadTo(292f, 720f, 308.54f, 720f)
                quadTo(319.29f, 720f, 327.14f, 714f)
                quadTo(335f, 708f, 339f, 699f)
                lineTo(376f, 596f)
                close()
                moveTo(397f, 541f)
                lineTo(479f, 311f)
                lineTo(481f, 311f)
                lineTo(563f, 541f)
                lineTo(397f, 541f)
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
                moveTo(141f, 820f)
                lineTo(821f, 820f)
                lineTo(821f, 140f)
                lineTo(141f, 140f)
                lineTo(141f, 820f)
                close()
                moveTo(141f, 140f)
                lineTo(141f, 820f)
                lineTo(141f, 140f)
                close()
            }
        }.build()
        return _FontDownload!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownload: ImageVector? = null
