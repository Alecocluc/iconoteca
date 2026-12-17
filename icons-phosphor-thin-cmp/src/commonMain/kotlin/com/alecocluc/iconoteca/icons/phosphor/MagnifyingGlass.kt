package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MagnifyingGlass: ImageVector
    get() {
        if (_MagnifyingGlass != null) {
            return _MagnifyingGlass!!
        }
        _MagnifyingGlass = ImageVector.Builder(
            name = "MagnifyingGlass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.83f, 221.17f)
                lineToRelative(-52.7f, -52.7f)
                arcToRelative(84.1f, 84.1f, 0f, true, false, -5.66f, 5.66f)
                lineToRelative(52.7f, 52.7f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(36f, 112f)
                arcToRelative(76f, 76f, 0f, true, true, 76f, 76f)
                arcTo(76.08f, 76.08f, 0f, false, true, 36f, 112f)
                close()
            }
        }.build()
        return _MagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlass: ImageVector? = null
