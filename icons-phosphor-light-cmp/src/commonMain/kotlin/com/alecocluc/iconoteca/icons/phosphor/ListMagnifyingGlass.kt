package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ListMagnifyingGlass: ImageVector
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
                moveTo(34f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, true, 34f, 64f)
                close()
                moveToRelative(6f, 70f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(88f, 52f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(108.24f, 10.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-21.49f, -21.48f)
                arcToRelative(38.06f, 38.06f, 0f, true, true, 8.49f, -8.49f)
                lineToRelative(21.48f, 21.49f)
                arcTo(6f, 6f, 0f, false, true, 236.24f, 196.24f)
                close()
                moveTo(184f, 170f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, -26f)
                arcTo(26f, 26f, 0f, false, false, 184f, 170f)
                close()
            }
        }.build()
        return _ListMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _ListMagnifyingGlass: ImageVector? = null
