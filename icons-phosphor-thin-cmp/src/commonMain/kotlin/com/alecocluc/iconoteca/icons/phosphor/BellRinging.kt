package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BellRinging: ImageVector
    get() {
        if (_BellRinging != null) {
            return _BellRinging!!
        }
        _BellRinging = ImageVector.Builder(
            name = "BellRinging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.13f, 67.55f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -1.84f, 0.45f)
                arcToRelative(4f, 4f, 0f, false, true, -3.55f, -2.16f)
                arcToRelative(99.41f, 99.41f, 0f, false, false, -34.87f, -38.46f)
                arcToRelative(4f, 4f, 0f, true, true, 4.26f, -6.76f)
                arcToRelative(107.34f, 107.34f, 0f, false, true, 37.71f, 41.54f)
                arcTo(4f, 4f, 0f, false, true, 222.13f, 67.55f)
                close()
                moveTo(39.26f, 65.84f)
                arcTo(99.41f, 99.41f, 0f, false, true, 74.13f, 27.38f)
                arcToRelative(4f, 4f, 0f, false, false, -4.26f, -6.76f)
                arcTo(107.34f, 107.34f, 0f, false, false, 32.16f, 62.16f)
                arcToRelative(4f, 4f, 0f, false, false, 1.71f, 5.39f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 1.84f, 0.45f)
                arcTo(4f, 4f, 0f, false, false, 39.26f, 65.84f)
                close()
                moveTo(218.36f, 178f)
                arcTo(12f, 12f, 0f, false, true, 208f, 196f)
                horizontalLineTo(163.77f)
                arcToRelative(36f, 36f, 0f, false, true, -71.54f, 0f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 37.64f, 178f)
                curveTo(47.17f, 161.56f, 52f, 139.37f, 52f, 112f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveTo(204f, 139.36f, 208.83f, 161.55f, 218.36f, 178f)
                close()
                moveTo(155.71f, 196f)
                horizontalLineTo(100.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                close()
                moveToRelative(55.73f, -14f)
                curveTo(201.19f, 164.34f, 196f, 140.79f, 196f, 112f)
                arcToRelative(68f, 68f, 0f, false, false, -136f, 0f)
                curveToRelative(0f, 28.8f, -5.19f, 52.34f, -15.44f, 70f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 4f)
                arcTo(3.89f, 3.89f, 0f, false, false, 48f, 188f)
                horizontalLineTo(208f)
                arcToRelative(3.89f, 3.89f, 0f, false, false, 3.43f, -2f)
                arcTo(4f, 4f, 0f, false, false, 211.44f, 182f)
                close()
            }
        }.build()
        return _BellRinging!!
    }

@Suppress("ObjectPropertyName")
private var _BellRinging: ImageVector? = null
