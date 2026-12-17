package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 56f)
                horizontalLineTo(180.28f)
                lineTo(166.65f, 35.56f)
                arcTo(8f, 8f, 0f, false, false, 160f, 32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -6.65f, 3.56f)
                lineTo(75.71f, 56f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 80f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 208f, 56f)
                close()
                moveToRelative(-44f, 76f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 164f, 132f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
