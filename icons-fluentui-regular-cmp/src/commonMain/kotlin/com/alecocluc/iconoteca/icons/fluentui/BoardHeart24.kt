package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardHeart24: ImageVector
    get() {
        if (_BoardHeart24 != null) {
            return _BoardHeart24!!
        }
        _BoardHeart24 = ImageVector.Builder(
            name = "BoardHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 5.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, -3.06f)
                horizontalLineToRelative(-12f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.19f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 21f)
                horizontalLineToRelative(7.12f)
                lineToRelative(-1.46f, -1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.91f, 0f, -1.66f, -0.7f, -1.74f, -1.59f)
                lineToRelative(-0.01f, -0.16f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2.67f)
                curveToRelative(0.45f, -0.41f, 0.96f, -0.71f, 1.5f, -0.9f)
                verticalLineTo(4f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.91f, 0f, 1.66f, 0.7f, 1.74f, 1.59f)
                lineToRelative(0.01f, 0.16f)
                verticalLineToRelative(5.28f)
                curveToRelative(0.52f, 0.06f, 1.03f, 0.2f, 1.5f, 0.45f)
                verticalLineTo(5.56f)
                close()
                moveTo(6.25f, 4f)
                horizontalLineToRelative(5.25f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-7f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.75f)
                horizontalLineToRelative(0.15f)
                close()
                moveToRelative(15.73f, 9.06f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, 0f, 5.11f)
                lineToRelative(-4.45f, 4.6f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-4.45f, -4.6f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, 0f, -5.11f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 4.94f, 0f)
                lineToRelative(0.04f, 0.04f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(3.42f, 3.42f, 0f, false, true, 4.94f, 0f)
                close()
            }
        }.build()
        return _BoardHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart24: ImageVector? = null
