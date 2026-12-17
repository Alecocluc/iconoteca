package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserRectangle: ImageVector
    get() {
        if (_UserRectangle != null) {
            return _UserRectangle!!
        }
        _UserRectangle = ImageVector.Builder(
            name = "UserRectangle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveTo(100f, 128f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 128f)
                close()
                moveToRelative(28f, 52f)
                arcToRelative(59.66f, 59.66f, 0f, false, true, 40.85f, 16f)
                horizontalLineTo(87.15f)
                arcTo(59.66f, 59.66f, 0f, false, true, 128f, 180f)
                close()
                moveToRelative(84f, 16f)
                horizontalLineTo(199.56f)
                arcTo(83.46f, 83.46f, 0f, false, false, 165f, 164.5f)
                arcToRelative(52f, 52f, 0f, true, false, -74f, 0f)
                arcTo(83.46f, 83.46f, 0f, false, false, 56.44f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _UserRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UserRectangle: ImageVector? = null
