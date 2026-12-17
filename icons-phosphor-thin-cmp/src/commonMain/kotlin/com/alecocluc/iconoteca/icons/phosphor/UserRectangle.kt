package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserRectangle: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(66f, 204f)
                arcToRelative(68f, 68f, 0f, false, true, 124f, 0f)
                close()
                moveToRelative(154f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(198.67f)
                arcToRelative(76.17f, 76.17f, 0f, false, false, -50.06f, -45.14f)
                arcToRelative(44f, 44f, 0f, true, false, -41.22f, 0f)
                arcTo(76.17f, 76.17f, 0f, false, false, 57.33f, 204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-92f, -44f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _UserRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UserRectangle: ImageVector? = null
