package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.ArrowUpOnSquare: ImageVector
    get() {
        if (_ArrowUpOnSquare != null) {
            return _ArrowUpOnSquare!!
        }
        _ArrowUpOnSquare = ImageVector.Builder(
            name = "ArrowUpOnSquare",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.66f)
                lineToRelative(1.95f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, -1.02f)
                lineToRelative(-3.25f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, 0f)
                lineTo(6.2f, 4.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 1.02f)
                lineToRelative(1.95f, -2.1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(7.5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.25f, 19f)
                horizontalLineToRelative(7.5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 16f, 16.75f)
                verticalLineToRelative(-7.5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 13.75f, 7f)
                close()
                moveToRelative(-3f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _ArrowUpOnSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpOnSquare: ImageVector? = null
