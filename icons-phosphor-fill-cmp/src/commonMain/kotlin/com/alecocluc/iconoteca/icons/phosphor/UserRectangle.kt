package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserRectangle: ImageVector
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
                moveTo(172f, 120f)
                arcToRelative(44f, 44f, 0f, true, true, -44f, -44f)
                arcTo(44f, 44f, 0f, false, true, 172f, 120f)
                close()
                moveToRelative(60f, -64f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(216f, 200f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineTo(54.68f)
                arcToRelative(80f, 80f, 0f, false, true, 29.41f, -34.84f)
                arcToRelative(4f, 4f, 0f, false, true, 4.83f, 0.31f)
                arcToRelative(59.82f, 59.82f, 0f, false, false, 78.16f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4.83f, -0.31f)
                arcTo(80f, 80f, 0f, false, true, 201.32f, 200f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _UserRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UserRectangle: ImageVector? = null
