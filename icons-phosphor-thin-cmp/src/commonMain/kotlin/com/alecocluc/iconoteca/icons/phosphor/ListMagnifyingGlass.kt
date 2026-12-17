package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ListMagnifyingGlass: ImageVector
    get() {
        if (_ListMagnifyingGlass != null) {
            return _ListMagnifyingGlass!!
        }
        _ListMagnifyingGlass = ImageVector.Builder(
            name = "ListMagnifyingGlass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(36f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 64f)
                close()
                moveToRelative(4f, 68f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(88f, 56f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(106.83f, 6.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-22.72f, -22.72f)
                arcToRelative(36.06f, 36.06f, 0f, true, true, 5.66f, -5.66f)
                lineToRelative(22.72f, 22.72f)
                arcTo(4f, 4f, 0f, false, true, 234.83f, 194.83f)
                close()
                moveTo(184f, 172f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 184f, 172f)
                close()
            }
        }.build()
        return _ListMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _ListMagnifyingGlass: ImageVector? = null
