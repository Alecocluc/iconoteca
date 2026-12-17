package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ListMagnifyingGlass: ImageVector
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
                moveTo(28f, 64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 64f)
                close()
                moveToRelative(12f, 76f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(80f, 40f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(120.49f, 20.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-18.08f, -18.08f)
                arcToRelative(44f, 44f, 0f, true, true, 17f, -17f)
                lineToRelative(18.08f, 18.07f)
                arcTo(12f, 12f, 0f, false, true, 240.49f, 200.49f)
                close()
                moveTo(184f, 164f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 184f, 164f)
                close()
            }
        }.build()
        return _ListMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _ListMagnifyingGlass: ImageVector? = null
