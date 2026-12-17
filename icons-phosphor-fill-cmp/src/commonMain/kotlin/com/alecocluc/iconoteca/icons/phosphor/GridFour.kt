package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GridFour: ImageVector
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
                moveTo(216f, 56f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(136f)
                verticalLineTo(44f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(60f)
                arcTo(16f, 16f, 0f, false, true, 216f, 56f)
                close()
                moveTo(116f, 40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(76f)
                verticalLineTo(44f)
                arcTo(4f, 4f, 0f, false, false, 116f, 40f)
                close()
                moveToRelative(96f, 96f)
                horizontalLineTo(136f)
                verticalLineToRelative(76f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(60f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(140f)
                arcTo(4f, 4f, 0f, false, false, 212f, 136f)
                close()
                moveTo(40f, 140f)
                verticalLineToRelative(60f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(136f)
                horizontalLineTo(44f)
                arcTo(4f, 4f, 0f, false, false, 40f, 140f)
                close()
            }
        }.build()
        return _GridFour!!
    }

@Suppress("ObjectPropertyName")
private var _GridFour: ImageVector? = null
