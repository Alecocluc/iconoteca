package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookStar20: ImageVector
    get() {
        if (_BookStar20 != null) {
            return _BookStar20!!
        }
        _BookStar20 = ImageVector.Builder(
            name = "BookStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(15f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                close()
                moveToRelative(-4.55f, 1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-0.83f, 1.77f)
                lineToRelative(-1.93f, 0.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, 0.87f)
                lineToRelative(1.43f, 1.33f)
                lineToRelative(-0.38f, 1.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.73f, 0.53f)
                lineToRelative(1.71f, -0.95f)
                lineToRelative(1.7f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.53f)
                lineToRelative(-0.38f, -1.91f)
                lineToRelative(1.43f, -1.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, -0.87f)
                lineToRelative(-1.93f, -0.23f)
                lineToRelative(-0.83f, -1.77f)
                close()
                moveToRelative(-0.94f, 2.44f)
                lineTo(10f, 6.7f)
                lineToRelative(0.49f, 1.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.39f, 0.29f)
                lineToRelative(1.14f, 0.14f)
                lineToRelative(-0.84f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.46f)
                lineToRelative(0.22f, 1.14f)
                lineToRelative(-1f, -0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0f)
                lineToRelative(-1f, 0.56f)
                lineToRelative(0.22f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.46f)
                lineToRelative(-0.84f, -0.78f)
                lineToRelative(1.14f, -0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.29f)
                close()
            }
        }.build()
        return _BookStar20!!
    }

@Suppress("ObjectPropertyName")
private var _BookStar20: ImageVector? = null
