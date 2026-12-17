package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudMoon: ImageVector
    get() {
        if (_CloudMoon != null) {
            return _CloudMoon!!
        }
        _CloudMoon = ImageVector.Builder(
            name = "CloudMoon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 76f)
                arcTo(72f, 72f, 0f, false, false, 148f, 77.81f)
                arcTo(68f, 68f, 0f, false, false, 95.27f, 13.72f)
                arcToRelative(4f, 4f, 0f, false, false, -4.79f, 4.8f)
                arcToRelative(60.05f, 60.05f, 0f, false, true, -72f, 72f)
                arcToRelative(4f, 4f, 0f, false, false, -4.8f, 4.8f)
                arcTo(68.2f, 68.2f, 0f, false, false, 48.17f, 140.1f)
                arcTo(48f, 48f, 0f, false, false, 84f, 220f)
                horizontalLineToRelative(80f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, -144f)
                close()
                moveTo(23.22f, 99.44f)
                arcTo(69.46f, 69.46f, 0f, false, false, 32f, 100f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                arcToRelative(69.74f, 69.74f, 0f, false, false, -0.56f, -8.79f)
                arcTo(59.66f, 59.66f, 0f, false, true, 140f, 80f)
                verticalLineToRelative(0.11f)
                arcToRelative(72.27f, 72.27f, 0f, false, false, -44.49f, 45.28f)
                arcTo(48.28f, 48.28f, 0f, false, false, 84f, 124f)
                arcToRelative(47.75f, 47.75f, 0f, false, false, -29.61f, 10.26f)
                arcTo(60.21f, 60.21f, 0f, false, true, 23.22f, 99.44f)
                close()
                moveTo(164f, 212f)
                horizontalLineTo(84f)
                arcToRelative(40f, 40f, 0f, true, true, 9.43f, -78.88f)
                arcTo(71.63f, 71.63f, 0f, false, false, 92f, 143.77f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0.46f)
                arcToRelative(64.3f, 64.3f, 0f, false, true, 2f, -12.67f)
                curveToRelative(0f, -0.12f, 0.07f, -0.24f, 0.09f, -0.36f)
                arcTo(64.06f, 64.06f, 0f, true, true, 164f, 212f)
                close()
            }
        }.build()
        return _CloudMoon!!
    }

@Suppress("ObjectPropertyName")
private var _CloudMoon: ImageVector? = null
