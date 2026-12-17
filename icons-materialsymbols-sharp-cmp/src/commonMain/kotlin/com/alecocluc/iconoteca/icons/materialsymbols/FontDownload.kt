package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FontDownload: ImageVector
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
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(141f, 820f)
                lineTo(821f, 820f)
                lineTo(821f, 140f)
                lineTo(141f, 140f)
                lineTo(141f, 820f)
                close()
                moveTo(141f, 820f)
                lineTo(141f, 140f)
                lineTo(141f, 820f)
                close()
            }
        }.build()
        return _FontDownload!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownload: ImageVector? = null
