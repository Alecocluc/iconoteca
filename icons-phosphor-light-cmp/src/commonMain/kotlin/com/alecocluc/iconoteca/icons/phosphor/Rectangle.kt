package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rectangle: ImageVector
    get() {
        if (_Rectangle != null) {
            return _Rectangle!!
        }
        _Rectangle = ImageVector.Builder(
            name = "Rectangle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 158f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Rectangle!!
    }

@Suppress("ObjectPropertyName")
private var _Rectangle: ImageVector? = null
