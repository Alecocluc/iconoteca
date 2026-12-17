package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Crosshair: ImageVector
    get() {
        if (_Crosshair != null) {
            return _Crosshair!!
        }
        _Crosshair = ImageVector.Builder(
            name = "Crosshair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 116f)
                horizontalLineToRelative(-4.72f)
                arcTo(100.21f, 100.21f, 0f, false, false, 140f, 28.72f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4.72f)
                arcTo(100.21f, 100.21f, 0f, false, false, 28.72f, 116f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4.72f)
                arcTo(100.21f, 100.21f, 0f, false, false, 116f, 227.28f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4.72f)
                arcTo(100.21f, 100.21f, 0f, false, false, 227.28f, 140f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-92f, 87f)
                verticalLineToRelative(-3f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(76.15f, 76.15f, 0f, false, true, -63f, -63f)
                horizontalLineToRelative(3f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(53f)
                arcToRelative(76.15f, 76.15f, 0f, false, true, 63f, -63f)
                verticalLineToRelative(3f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(53f)
                arcToRelative(76.15f, 76.15f, 0f, false, true, 63f, 63f)
                horizontalLineToRelative(-3f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(3f)
                arcTo(76.15f, 76.15f, 0f, false, true, 140f, 203f)
                close()
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
            }
        }.build()
        return _Crosshair!!
    }

@Suppress("ObjectPropertyName")
private var _Crosshair: ImageVector? = null
