package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkCell: ImageVector
    get() {
        if (_NetworkCell != null) {
            return _NetworkCell!!
        }
        _NetworkCell = ImageVector.Builder(
            name = "NetworkCell",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(686f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 224f)
                lineTo(686f, 358f)
                lineTo(686f, 820f)
                close()
            }
        }.build()
        return _NetworkCell!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkCell: ImageVector? = null
