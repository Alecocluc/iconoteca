package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MagnifyingGlassPlus: ImageVector
    get() {
        if (_MagnifyingGlassPlus != null) {
            return _MagnifyingGlassPlus!!
        }
        _MagnifyingGlassPlus = ImageVector.Builder(
            name = "MagnifyingGlassPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(118f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(118f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(26f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(26f)
                arcTo(6f, 6f, 0f, false, true, 150f, 112f)
                close()
                moveToRelative(78.24f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-51.38f, -51.38f)
                arcToRelative(86.15f, 86.15f, 0f, true, true, 8.48f, -8.48f)
                lineToRelative(51.38f, 51.38f)
                arcTo(6f, 6f, 0f, false, true, 228.24f, 228.24f)
                close()
                moveTo(112f, 186f)
                arcToRelative(74f, 74f, 0f, true, false, -74f, -74f)
                arcTo(74.09f, 74.09f, 0f, false, false, 112f, 186f)
                close()
            }
        }.build()
        return _MagnifyingGlassPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassPlus: ImageVector? = null
