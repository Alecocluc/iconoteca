package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaylistPlay: ImageVector
    get() {
        if (_PlaylistPlay != null) {
            return _PlaylistPlay!!
        }
        _PlaylistPlay = ImageVector.Builder(
            name = "PlaylistPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 630f)
                lineTo(120f, 570f)
                lineTo(426f, 570f)
                lineTo(426f, 630f)
                lineTo(120f, 630f)
                close()
                moveTo(120f, 465f)
                lineTo(120f, 405f)
                lineTo(593f, 405f)
                lineTo(593f, 465f)
                lineTo(120f, 465f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(593f, 240f)
                lineTo(593f, 300f)
                lineTo(120f, 300f)
                close()
                moveTo(662f, 840f)
                lineTo(662f, 518f)
                lineTo(880f, 679f)
                lineTo(662f, 840f)
                close()
            }
        }.build()
        return _PlaylistPlay!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistPlay: ImageVector? = null
