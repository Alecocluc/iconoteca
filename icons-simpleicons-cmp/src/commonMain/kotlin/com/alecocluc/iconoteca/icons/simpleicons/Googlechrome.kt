package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlechrome: ImageVector
    get() {
        if (_Googlechrome != null) {
            return _Googlechrome!!
        }
        _Googlechrome = ImageVector.Builder(
            name = "Googlechrome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(8.21f, 0f, 4.831f, 1.757f, 2.632f, 4.501f)
                lineToRelative(3.953f, 6.848f)
                arcTo(5.454f, 5.454f, 0f, false, true, 12f, 6.545f)
                horizontalLineToRelative(10.691f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveTo(1.931f, 5.47f)
                arcTo(11.943f, 11.943f, 0f, false, false, 0f, 12f)
                curveToRelative(0f, 6.012f, 4.42f, 10.991f, 10.189f, 11.864f)
                lineToRelative(3.953f, -6.847f)
                arcToRelative(5.45f, 5.45f, 0f, false, true, -6.865f, -2.29f)
                close()
                moveToRelative(13.342f, 2.166f)
                arcToRelative(5.446f, 5.446f, 0f, false, true, 1.45f, 7.09f)
                lineToRelative(0.002f, 0.001f)
                horizontalLineToRelative(-0.002f)
                lineToRelative(-5.344f, 9.257f)
                curveToRelative(0.206f, 0.01f, 0.413f, 0.016f, 0.621f, 0.016f)
                curveToRelative(6.627f, 0f, 12f, -5.373f, 12f, -12f)
                curveToRelative(0f, -1.54f, -0.29f, -3.011f, -0.818f, -4.364f)
                close()
                moveTo(12f, 16.364f)
                arcToRelative(4.364f, 4.364f, 0f, true, true, 0f, -8.728f)
                arcToRelative(4.364f, 4.364f, 0f, false, true, 0f, 8.728f)
                close()
            }
        }.build()
        return _Googlechrome!!
    }

@Suppress("ObjectPropertyName")
private var _Googlechrome: ImageVector? = null
