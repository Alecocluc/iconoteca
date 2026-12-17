package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GridFour: ImageVector
    get() {
        if (_GridFour != null) {
            return _GridFour!!
        }
        _GridFour = ImageVector.Builder(
            name = "GridFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 42f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 200f, 42f)
                close()
                moveToRelative(2f, 14f)
                verticalLineToRelative(66f)
                horizontalLineTo(134f)
                verticalLineTo(54f)
                horizontalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 202f, 56f)
                close()
                moveTo(56f, 54f)
                horizontalLineToRelative(66f)
                verticalLineToRelative(68f)
                horizontalLineTo(54f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 56f, 54f)
                close()
                moveTo(54f, 200f)
                verticalLineTo(134f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(68f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 200f)
                close()
                moveToRelative(146f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(134f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 200f, 202f)
                close()
            }
        }.build()
        return _GridFour!!
    }

@Suppress("ObjectPropertyName")
private var _GridFour: ImageVector? = null
