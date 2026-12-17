package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MagnifyingGlass: ImageVector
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
                moveTo(168f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, -56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 168f, 112f)
                close()
                moveToRelative(61.66f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-50.06f, -50.07f)
                arcToRelative(88f, 88f, 0f, true, true, 11.32f, -11.31f)
                lineToRelative(50.06f, 50.06f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 229.66f)
                close()
                moveTo(112f, 184f)
                arcToRelative(72f, 72f, 0f, true, false, -72f, -72f)
                arcTo(72.08f, 72.08f, 0f, false, false, 112f, 184f)
                close()
            }
        }.build()
        return _MagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlass: ImageVector? = null
