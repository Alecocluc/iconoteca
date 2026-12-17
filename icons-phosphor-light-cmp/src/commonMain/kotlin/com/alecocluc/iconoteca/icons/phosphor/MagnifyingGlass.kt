package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MagnifyingGlass: ImageVector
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
                moveTo(228.24f, 219.76f)
                lineToRelative(-51.38f, -51.38f)
                arcToRelative(86.15f, 86.15f, 0f, true, false, -8.48f, 8.48f)
                lineToRelative(51.38f, 51.38f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(38f, 112f)
                arcToRelative(74f, 74f, 0f, true, true, 74f, 74f)
                arcTo(74.09f, 74.09f, 0f, false, true, 38f, 112f)
                close()
            }
        }.build()
        return _MagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlass: ImageVector? = null
