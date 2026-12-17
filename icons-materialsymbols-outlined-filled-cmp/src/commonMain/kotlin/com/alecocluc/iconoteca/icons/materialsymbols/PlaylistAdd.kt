package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaylistAdd: ImageVector
    get() {
        if (_PlaylistAdd != null) {
            return _PlaylistAdd!!
        }
        _PlaylistAdd = ImageVector.Builder(
            name = "PlaylistAdd",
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
                lineTo(420f, 570f)
                lineTo(420f, 630f)
                lineTo(120f, 630f)
                close()
                moveTo(120f, 465f)
                lineTo(120f, 405f)
                lineTo(590f, 405f)
                lineTo(590f, 465f)
                lineTo(120f, 465f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(590f, 240f)
                lineTo(590f, 300f)
                lineTo(120f, 300f)
                close()
                moveTo(650f, 800f)
                lineTo(650f, 630f)
                lineTo(480f, 630f)
                lineTo(480f, 570f)
                lineTo(650f, 570f)
                lineTo(650f, 400f)
                lineTo(710f, 400f)
                lineTo(710f, 570f)
                lineTo(880f, 570f)
                lineTo(880f, 630f)
                lineTo(710f, 630f)
                lineTo(710f, 800f)
                lineTo(650f, 800f)
                close()
            }
        }.build()
        return _PlaylistAdd!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistAdd: ImageVector? = null
