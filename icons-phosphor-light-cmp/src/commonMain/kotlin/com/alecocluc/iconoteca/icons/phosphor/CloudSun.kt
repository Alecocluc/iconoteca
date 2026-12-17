package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudSun: ImageVector
    get() {
        if (_CloudSun != null) {
            return _CloudSun!!
        }
        _CloudSun = ImageVector.Builder(
            name = "CloudSun",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 74f)
                arcToRelative(74.15f, 74.15f, 0f, false, false, -21.18f, 3.09f)
                arcToRelative(54.08f, 54.08f, 0f, false, false, -11.14f, -13.61f)
                lineToRelative(10.52f, -15f)
                arcToRelative(6f, 6f, 0f, true, false, -9.83f, -6.89f)
                lineToRelative(-10.52f, 15f)
                arcTo(53.9f, 53.9f, 0f, false, false, 88f, 50f)
                curveToRelative(-1.15f, 0f, -2.28f, 0f, -3.41f, 0.12f)
                lineTo(81.4f, 32.05f)
                arcToRelative(6f, 6f, 0f, true, false, -11.81f, 2.09f)
                lineTo(72.77f, 52.2f)
                arcTo(54f, 54f, 0f, false, false, 47.52f, 68.32f)
                lineTo(32.47f, 57.78f)
                arcToRelative(6f, 6f, 0f, false, false, -6.89f, 9.83f)
                lineToRelative(15f, 10.52f)
                arcTo(53.7f, 53.7f, 0f, false, false, 34f, 104f)
                curveToRelative(0f, 1.13f, 0f, 2.26f, 0.12f, 3.39f)
                lineToRelative(-18.07f, 3.18f)
                arcToRelative(6f, 6f, 0f, false, false, 1f, 11.91f)
                arcToRelative(6.38f, 6.38f, 0f, false, false, 1.05f, -0.09f)
                lineTo(36.2f, 119.2f)
                arcToRelative(53.51f, 53.51f, 0f, false, false, 7.08f, 15f)
                arcTo(50f, 50f, 0f, false, false, 76f, 222f)
                horizontalLineToRelative(80f)
                arcToRelative(74f, 74f, 0f, false, false, 0f, -148f)
                close()
                moveTo(46f, 104f)
                arcToRelative(42f, 42f, 0f, false, true, 77.48f, -22.49f)
                arcTo(74.29f, 74.29f, 0f, false, false, 86.2f, 123f)
                arcTo(50.36f, 50.36f, 0f, false, false, 76f, 122f)
                arcToRelative(49.65f, 49.65f, 0f, false, false, -22.79f, 5.52f)
                arcTo(42f, 42f, 0f, false, true, 46f, 104f)
                close()
                moveTo(156f, 210f)
                horizontalLineTo(76f)
                arcToRelative(38f, 38f, 0f, true, true, 7.08f, -75.34f)
                arcToRelative(75.84f, 75.84f, 0f, false, false, -1.07f, 9f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0.7f)
                arcToRelative(61.54f, 61.54f, 0f, false, true, 2f, -12.24f)
                curveToRelative(0f, -0.15f, 0.08f, -0.29f, 0.11f, -0.43f)
                arcTo(62.06f, 62.06f, 0f, true, true, 156f, 210f)
                close()
            }
        }.build()
        return _CloudSun!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSun: ImageVector? = null
