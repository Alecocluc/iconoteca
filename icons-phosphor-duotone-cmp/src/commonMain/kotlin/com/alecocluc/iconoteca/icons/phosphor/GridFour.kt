package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GridFour: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(136f)
                verticalLineTo(56f)
                horizontalLineToRelative(64f)
                close()
                moveTo(120f, 56f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
                moveTo(56f, 136f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                close()
                moveToRelative(144f, 64f)
                horizontalLineTo(136f)
                verticalLineTo(136f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(64f)
                close()
            }
        }.build()
        return _GridFour!!
    }

@Suppress("ObjectPropertyName")
private var _GridFour: ImageVector? = null
