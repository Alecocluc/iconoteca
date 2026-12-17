package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Brain: ImageVector
    get() {
        if (_Brain != null) {
            return _Brain!!
        }
        _Brain = ImageVector.Builder(
            name = "Brain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 124f)
                arcToRelative(54.13f, 54.13f, 0f, false, false, -32f, -49.33f)
                verticalLineTo(72f)
                arcToRelative(46f, 46f, 0f, false, false, -86f, -22.67f)
                arcTo(46f, 46f, 0f, false, false, 42f, 72f)
                verticalLineToRelative(2.67f)
                arcToRelative(54f, 54f, 0f, false, false, 0f, 98.63f)
                verticalLineTo(176f)
                arcToRelative(46f, 46f, 0f, false, false, 86f, 22.67f)
                arcTo(46f, 46f, 0f, false, false, 214f, 176f)
                verticalLineToRelative(-2.7f)
                arcTo(54.07f, 54.07f, 0f, false, false, 246f, 124f)
                close()
                moveTo(88f, 210f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, -32.94f)
                arcTo(53.67f, 53.67f, 0f, false, false, 64f, 178f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(64f)
                arcTo(42f, 42f, 0f, false, true, 50f, 84.39f)
                arcToRelative(6f, 6f, 0f, false, false, 4f, -5.66f)
                verticalLineTo(72f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(73.05f)
                arcTo(45.89f, 45.89f, 0f, false, false, 88f, 130f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                close()
                moveToRelative(104f, -44f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(53.67f, 53.67f, 0f, false, false, 10f, -0.94f)
                arcTo(34f, 34f, 0f, true, true, 168f, 142f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                arcToRelative(45.89f, 45.89f, 0f, false, false, -34f, 15.05f)
                verticalLineTo(72f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(6.73f)
                arcToRelative(6f, 6f, 0f, false, false, 4f, 5.66f)
                arcTo(42f, 42f, 0f, false, true, 192f, 166f)
                close()
                moveToRelative(14f, -54f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-4f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, -34f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(4f)
                arcTo(6f, 6f, 0f, false, true, 206f, 112f)
                close()
                moveTo(60f, 118f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(4f)
                arcTo(22f, 22f, 0f, false, false, 82f, 84f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(4f)
                arcTo(34f, 34f, 0f, false, true, 60f, 118f)
                close()
            }
        }.build()
        return _Brain!!
    }

@Suppress("ObjectPropertyName")
private var _Brain: ImageVector? = null
