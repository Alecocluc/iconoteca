package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaylistAddCheck: ImageVector
    get() {
        if (_PlaylistAddCheck != null) {
            return _PlaylistAddCheck!!
        }
        _PlaylistAddCheck = ImageVector.Builder(
            name = "PlaylistAddCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 629f)
                lineTo(120f, 569f)
                lineTo(426f, 569f)
                lineTo(426f, 629f)
                lineTo(120f, 629f)
                close()
                moveTo(120f, 464f)
                lineTo(120f, 404f)
                lineTo(593f, 404f)
                lineTo(593f, 464f)
                lineTo(120f, 464f)
                close()
                moveTo(120f, 299f)
                lineTo(120f, 239f)
                lineTo(593f, 239f)
                lineTo(593f, 299f)
                lineTo(120f, 299f)
                close()
                moveTo(652f, 759f)
                lineTo(516f, 623f)
                lineTo(558f, 580f)
                lineTo(652f, 673f)
                lineTo(837f, 488f)
                lineTo(880f, 531f)
                lineTo(652f, 759f)
                close()
            }
        }.build()
        return _PlaylistAddCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistAddCheck: ImageVector? = null
