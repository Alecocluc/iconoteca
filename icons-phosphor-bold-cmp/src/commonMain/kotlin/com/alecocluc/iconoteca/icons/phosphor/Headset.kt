package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Headset: ImageVector
    get() {
        if (_Headset != null) {
            return _Headset!!
        }
        _Headset = ImageVector.Builder(
            name = "Headset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.73f, 51.85f)
                arcTo(108.07f, 108.07f, 0f, false, false, 20f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(144f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(44.84f)
                arcTo(84.05f, 84.05f, 0f, false, true, 128f, 44f)
                horizontalLineToRelative(0.64f)
                arcToRelative(83.7f, 83.7f, 0f, false, true, 82.52f, 72f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(40f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(19.6f)
                arcTo(20f, 20f, 0f, false, true, 192f, 228f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(128f)
                arcTo(107.34f, 107.34f, 0f, false, false, 204.73f, 51.85f)
                close()
                moveTo(64f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(140f)
                close()
                moveToRelative(124f, 44f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(48f)
                horizontalLineTo(192f)
                arcTo(4f, 4f, 0f, false, true, 188f, 184f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
