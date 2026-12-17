package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Micro.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3.5f)
                curveToRelative(0f, 0.563f, 0.186f, 1.082f, 0.5f, 1.5f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(5.25f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2.25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 1.714f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.75f, 3.5f)
                close()
                moveToRelative(3.499f, 0f)
                verticalLineToRelative(-0.038f)
                arcTo(1f, 1f, 0f, true, false, 6.25f, 4.5f)
                horizontalLineToRelative(1f)
                lineToRelative(-0.001f, -1f)
                close()
                moveToRelative(2.5f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.962f)
                lineToRelative(0.001f, 0.038f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.999f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 8.5f)
                horizontalLineTo(2f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(8.5f)
                close()
                moveTo(8.75f, 14f)
                verticalLineTo(8.5f)
                horizontalLineTo(14f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8.75f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
