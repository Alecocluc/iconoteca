package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GridFour: ImageVector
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
                moveTo(200f, 36f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-4f, 80f)
                horizontalLineTo(140f)
                verticalLineTo(60f)
                horizontalLineToRelative(56f)
                close()
                moveTo(116f, 60f)
                verticalLineToRelative(56f)
                horizontalLineTo(60f)
                verticalLineTo(60f)
                close()
                moveTo(60f, 140f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(56f)
                horizontalLineTo(60f)
                close()
                moveToRelative(80f, 56f)
                verticalLineTo(140f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _GridFour!!
    }

@Suppress("ObjectPropertyName")
private var _GridFour: ImageVector? = null
