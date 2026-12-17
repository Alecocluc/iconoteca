package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserCircleGear: ImageVector
    get() {
        if (_UserCircleGear != null) {
            return _UserCircleGear!!
        }
        _UserCircleGear = ImageVector.Builder(
            name = "UserCircleGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.25f, 64.8f)
                lineToRelative(-5.92f, -3.41f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -10.78f)
                lineToRelative(5.92f, -3.41f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -10.4f)
                lineToRelative(-5.93f, 3.43f)
                arcTo(22f, 22f, 0f, false, false, 206f, 34.84f)
                verticalLineTo(28f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(6.84f)
                arcToRelative(22f, 22f, 0f, false, false, -9.32f, 5.39f)
                lineToRelative(-5.93f, -3.43f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 10.4f)
                lineToRelative(5.92f, 3.41f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, 10.78f)
                lineToRelative(-5.92f, 3.41f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 10.4f)
                lineToRelative(5.93f, -3.43f)
                arcTo(22f, 22f, 0f, false, false, 194f, 77.16f)
                verticalLineTo(84f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(77.16f)
                arcToRelative(22f, 22f, 0f, false, false, 9.32f, -5.39f)
                lineToRelative(5.93f, 3.43f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -10.4f)
                close()
                moveTo(200f, 66f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 200f, 66f)
                close()
                moveToRelative(21.68f, 40.08f)
                arcToRelative(6f, 6f, 0f, false, false, -4.92f, 6.91f)
                arcTo(91.76f, 91.76f, 0f, false, true, 218f, 128f)
                arcToRelative(89.65f, 89.65f, 0f, false, true, -24.49f, 61.64f)
                arcToRelative(77.53f, 77.53f, 0f, false, false, -40f, -31.38f)
                arcToRelative(46f, 46f, 0f, true, false, -51f, 0f)
                arcToRelative(77.53f, 77.53f, 0f, false, false, -40f, 31.38f)
                arcTo(89.95f, 89.95f, 0f, false, true, 128f, 38f)
                arcToRelative(91.66f, 91.66f, 0f, false, true, 15f, 1.24f)
                arcToRelative(6f, 6f, 0f, true, false, 2f, -11.83f)
                arcToRelative(102f, 102f, 0f, true, false, 50f, 177.44f)
                curveToRelative(0.65f, 1.36f, 1.68f, 0f, 2.34f, -2.11f)
                arcTo(102f, 102f, 0f, false, false, 228.59f, 111f)
                arcTo(6f, 6f, 0f, false, false, 221.68f, 106.08f)
                close()
                moveTo(94f, 120f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 120f)
                close()
                moveTo(71.44f, 198f)
                arcToRelative(66f, 66f, 0f, false, true, 113.12f, 0f)
                arcToRelative(89.8f, 89.8f, 0f, false, true, -113.12f, 0f)
                close()
            }
        }.build()
        return _UserCircleGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircleGear: ImageVector? = null
