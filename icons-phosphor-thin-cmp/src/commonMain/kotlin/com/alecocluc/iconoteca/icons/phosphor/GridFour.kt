package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GridFour: ImageVector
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
                moveTo(200f, 44f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
                moveToRelative(4f, 12f)
                verticalLineToRelative(68f)
                horizontalLineTo(132f)
                verticalLineTo(52f)
                horizontalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 204f, 56f)
                close()
                moveTo(56f, 52f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(72f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 56f, 52f)
                close()
                moveTo(52f, 200f)
                verticalLineTo(132f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 200f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(132f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _GridFour!!
    }

@Suppress("ObjectPropertyName")
private var _GridFour: ImageVector? = null
