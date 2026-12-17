package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MimoDisconnect: ImageVector
    get() {
        if (_MimoDisconnect != null) {
            return _MimoDisconnect!!
        }
        _MimoDisconnect = ImageVector.Builder(
            name = "MimoDisconnect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(818f, 883f)
                lineTo(655f, 720f)
                lineTo(652f, 720f)
                lineTo(700f, 766f)
                lineTo(700f, 840f)
                lineTo(260f, 840f)
                lineTo(260f, 767f)
                lineTo(307f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(140f, 120f)
                lineTo(140f, 206f)
                lineTo(28f, 94f)
                lineTo(71f, 51f)
                lineTo(861f, 840f)
                lineTo(818f, 883f)
                close()
                moveTo(825f, 720f)
                lineTo(225f, 120f)
                lineTo(881f, 120f)
                lineTo(881f, 720f)
                lineTo(825f, 720f)
                close()
            }
        }.build()
        return _MimoDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _MimoDisconnect: ImageVector? = null
