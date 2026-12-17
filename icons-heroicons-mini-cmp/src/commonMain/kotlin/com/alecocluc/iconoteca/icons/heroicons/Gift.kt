package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4f, -3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4f, 3f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 6f, 2f, 6.56f, 2f, 7.25f)
                verticalLineToRelative(0.5f)
                curveTo(2f, 8.44f, 2.56f, 9f, 3.25f, 9f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                curveTo(17.44f, 9f, 18f, 8.44f, 18f, 7.75f)
                verticalLineToRelative(-0.5f)
                curveTo(18f, 6.56f, 17.44f, 6f, 16.75f, 6f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-1f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 10.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 18f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(10.75f, 18f)
                verticalLineToRelative(-7.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14.25f, 18f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
