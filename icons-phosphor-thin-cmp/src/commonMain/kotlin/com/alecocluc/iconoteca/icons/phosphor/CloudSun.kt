package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudSun: ImageVector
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
                moveTo(156f, 76f)
                arcToRelative(71.85f, 71.85f, 0f, false, false, -22.14f, 3.48f)
                arcTo(51.78f, 51.78f, 0f, false, false, 121f, 63.83f)
                lineToRelative(11.56f, -16.51f)
                arcTo(4f, 4f, 0f, false, false, 126f, 42.73f)
                lineTo(114.45f, 59.24f)
                arcTo(52f, 52f, 0f, false, false, 88f, 52f)
                curveToRelative(-1.71f, 0f, -3.4f, 0.09f, -5.06f, 0.25f)
                lineTo(79.44f, 32.4f)
                arcToRelative(4f, 4f, 0f, false, false, -7.88f, 1.39f)
                lineToRelative(3.5f, 19.84f)
                arcTo(52.19f, 52.19f, 0f, false, false, 47.85f, 71f)
                lineTo(31.32f, 59.42f)
                arcTo(4f, 4f, 0f, true, false, 26.73f, 66f)
                lineTo(43.26f, 77.54f)
                arcTo(51.63f, 51.63f, 0f, false, false, 36f, 104f)
                curveToRelative(0f, 1.69f, 0.09f, 3.37f, 0.25f, 5f)
                lineToRelative(-19.85f, 3.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0.69f, 7.94f)
                arcToRelative(4.23f, 4.23f, 0f, false, false, 0.7f, -0.06f)
                lineToRelative(19.85f, -3.5f)
                arcTo(52.07f, 52.07f, 0f, false, false, 46f, 134.6f)
                arcTo(48f, 48f, 0f, false, false, 76f, 220f)
                horizontalLineToRelative(80f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, -144f)
                close()
                moveTo(44f, 104f)
                arcToRelative(44f, 44f, 0f, false, true, 82.33f, -21.61f)
                arcToRelative(72.23f, 72.23f, 0f, false, false, -38.82f, 43f)
                arcTo(48.28f, 48.28f, 0f, false, false, 76f, 124f)
                arcToRelative(47.76f, 47.76f, 0f, false, false, -23.4f, 6.11f)
                arcTo(44f, 44f, 0f, false, true, 44f, 104f)
                close()
                moveTo(156f, 212f)
                horizontalLineTo(76f)
                arcToRelative(40f, 40f, 0f, true, true, 9.43f, -78.88f)
                arcTo(71.63f, 71.63f, 0f, false, false, 84f, 143.77f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0.46f)
                arcToRelative(64.3f, 64.3f, 0f, false, true, 2f, -12.67f)
                curveToRelative(0f, -0.12f, 0.07f, -0.24f, 0.09f, -0.36f)
                arcTo(64.06f, 64.06f, 0f, true, true, 156f, 212f)
                close()
            }
        }.build()
        return _CloudSun!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSun: ImageVector? = null
