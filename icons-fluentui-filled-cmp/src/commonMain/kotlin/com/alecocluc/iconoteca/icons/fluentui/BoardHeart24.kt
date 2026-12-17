package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardHeart24: ImageVector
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
                moveTo(11.5f, 21f)
                verticalLineToRelative(-1.93f)
                lineToRelative(-0.2f, -0.2f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0.2f, -6.7f)
                verticalLineTo(9.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.44f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 21f)
                horizontalLineToRelative(5.25f)
                close()
                moveToRelative(10f, -15.25f)
                verticalLineToRelative(5.73f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -4.5f, 0.3f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -4f, -0.52f)
                verticalLineTo(2.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.25f, 3.06f)
                verticalLineToRelative(0.19f)
                close()
                moveToRelative(-10f, 11.73f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, 0.52f, -4.42f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 4.94f, 0f)
                lineToRelative(0.04f, 0.04f)
                lineToRelative(0.04f, -0.04f)
                lineToRelative(0.2f, -0.2f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 4.74f, 0.2f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, 0f, 5.11f)
                lineToRelative(-4.45f, 4.6f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-4.45f, -4.6f)
                curveToRelative(-0.2f, -0.21f, -0.38f, -0.44f, -0.52f, -0.69f)
                close()
                moveToRelative(0f, -9.48f)
                verticalLineTo(2.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 5.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _BoardHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart24: ImageVector? = null
