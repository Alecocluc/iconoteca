package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FontDownload: ImageVector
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
                moveTo(264f, 720f)
                lineTo(331f, 720f)
                lineTo(376f, 596f)
                lineTo(585f, 596f)
                lineTo(630f, 720f)
                lineTo(696f, 720f)
                lineTo(512f, 240f)
                lineTo(447f, 240f)
                lineTo(264f, 720f)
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
