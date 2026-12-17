package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudMoon: ImageVector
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
                moveTo(164f, 68f)
                curveToRelative(-1.66f, 0f, -3.31f, 0.06f, -4.95f, 0.16f)
                arcToRelative(75.93f, 75.93f, 0f, false, false, -58f, -62.23f)
                arcTo(12f, 12f, 0f, false, false, 86.68f, 20.31f)
                arcTo(52.05f, 52.05f, 0f, false, true, 24.3f, 82.68f)
                arcTo(12f, 12f, 0f, false, false, 9.93f, 97.07f)
                arcToRelative(76.61f, 76.61f, 0f, false, false, 27.91f, 43.27f)
                arcTo(56f, 56f, 0f, false, false, 84f, 228f)
                horizontalLineToRelative(80f)
                arcToRelative(80f, 80f, 0f, false, false, 0f, -160f)
                close()
                moveTo(111.89f, 36f)
                arcToRelative(51.64f, 51.64f, 0f, false, true, 23.68f, 37.17f)
                arcToRelative(80.39f, 80.39f, 0f, false, false, -45.18f, 43.15f)
                arcTo(56.5f, 56.5f, 0f, false, false, 84f, 116f)
                arcToRelative(55.69f, 55.69f, 0f, false, false, -28.23f, 7.66f)
                arcToRelative(52.69f, 52.69f, 0f, false, true, -15.63f, -15.77f)
                arcTo(76.11f, 76.11f, 0f, false, false, 111.89f, 36f)
                close()
                moveTo(164f, 204f)
                horizontalLineTo(84f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(0.28f)
                curveToRelative(-0.11f, 1.1f, -0.2f, 2.2f, -0.26f, 3.3f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 1.4f)
                arcToRelative(55.78f, 55.78f, 0f, false, true, 1.74f, -11f)
                lineToRelative(0.15f, -0.55f)
                arcTo(56.06f, 56.06f, 0f, true, true, 164f, 204f)
                close()
            }
        }.build()
        return _CloudMoon!!
    }

@Suppress("ObjectPropertyName")
private var _CloudMoon: ImageVector? = null
