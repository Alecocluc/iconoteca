package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Session: ImageVector
    get() {
        if (_Session != null) {
            return _Session!!
        }
        _Session = ImageVector.Builder(
            name = "Session",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.431f, 12.193f)
                lineToRelative(-4.53f, -2.51f)
                horizontalLineToRelative(3.071f)
                arcToRelative(4.847f, 4.847f, 0f, false, false, 4.842f, -4.841f)
                arcTo(4.848f, 4.848f, 0f, false, false, 17.972f, 0f)
                horizontalLineTo(7.252f)
                arcToRelative(6.073f, 6.073f, 0f, false, false, -6.066f, 6.066f)
                arcToRelative(6.566f, 6.566f, 0f, false, false, 3.383f, 5.741f)
                lineToRelative(4.53f, 2.51f)
                horizontalLineTo(6.028f)
                arcToRelative(4.847f, 4.847f, 0f, false, false, -4.842f, 4.841f)
                arcTo(4.848f, 4.848f, 0f, false, false, 6.028f, 24f)
                horizontalLineToRelative(10.72f)
                arcToRelative(6.073f, 6.073f, 0f, false, false, 6.066f, -6.066f)
                arcToRelative(6.568f, 6.568f, 0f, false, false, -3.383f, -5.741f)
                close()
                moveToRelative(-14.136f, -1.7f)
                arcToRelative(5.065f, 5.065f, 0f, false, true, -2.607f, -4.309f)
                curveTo(2.627f, 3.61f, 4.79f, 1.5f, 7.367f, 1.5f)
                horizontalLineToRelative(10.508f)
                curveToRelative(1.797f, 0f, 3.345f, 1.378f, 3.434f, 3.173f)
                arcToRelative(3.345f, 3.345f, 0f, false, true, -3.337f, 3.51f)
                horizontalLineTo(11.92f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, -0.67f, 0.67f)
                lineToRelative(-0.001f, 4.94f)
                close()
                moveTo(16.633f, 22.5f)
                horizontalLineTo(6.124f)
                curveToRelative(-1.797f, 0f, -3.345f, -1.378f, -3.434f, -3.173f)
                arcToRelative(3.345f, 3.345f, 0f, false, true, 3.337f, -3.51f)
                horizontalLineToRelative(6.053f)
                curveToRelative(0.37f, 0f, 0.67f, -0.3f, 0.67f, -0.67f)
                verticalLineToRelative(-4.94f)
                lineToRelative(5.954f, 3.3f)
                arcToRelative(5.065f, 5.065f, 0f, false, true, 2.608f, 4.309f)
                curveToRelative(0.06f, 2.575f, -2.103f, 4.684f, -4.679f, 4.684f)
            }
        }.build()
        return _Session!!
    }

@Suppress("ObjectPropertyName")
private var _Session: ImageVector? = null
