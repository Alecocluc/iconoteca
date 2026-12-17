package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudMoon: ImageVector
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
                moveTo(164f, 74f)
                arcToRelative(74.41f, 74.41f, 0f, false, false, -14.17f, 1.36f)
                arcTo(70f, 70f, 0f, false, false, 95.72f, 11.77f)
                arcTo(6f, 6f, 0f, false, false, 88.53f, 19f)
                arcTo(58.06f, 58.06f, 0f, false, true, 19f, 88.53f)
                arcToRelative(6f, 6f, 0f, false, false, -7.19f, 7.19f)
                arcToRelative(70.22f, 70.22f, 0f, false, false, 33.3f, 44.95f)
                arcTo(50f, 50f, 0f, false, false, 84f, 222f)
                horizontalLineToRelative(80f)
                arcToRelative(74f, 74f, 0f, false, false, 0f, -148f)
                close()
                moveTo(26.22f, 101.76f)
                quadTo(29.1f, 102f, 32f, 102f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, 70f, -70f)
                curveToRelative(0f, -1.94f, -0.08f, -3.88f, -0.24f, -5.8f)
                arcTo(57.64f, 57.64f, 0f, false, true, 138f, 78.71f)
                arcTo(74.32f, 74.32f, 0f, false, false, 94.2f, 123f)
                arcTo(50.36f, 50.36f, 0f, false, false, 84f, 122f)
                arcToRelative(49.74f, 49.74f, 0f, false, false, -29.86f, 9.92f)
                arcTo(58.24f, 58.24f, 0f, false, true, 26.22f, 101.76f)
                close()
                moveTo(164f, 210f)
                horizontalLineTo(84f)
                arcToRelative(38f, 38f, 0f, true, true, 7.08f, -75.34f)
                arcToRelative(75.84f, 75.84f, 0f, false, false, -1.07f, 9f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0.7f)
                arcToRelative(61.54f, 61.54f, 0f, false, true, 2f, -12.24f)
                curveToRelative(0f, -0.15f, 0.08f, -0.29f, 0.11f, -0.43f)
                arcTo(62.06f, 62.06f, 0f, true, true, 164f, 210f)
                close()
            }
        }.build()
        return _CloudMoon!!
    }

@Suppress("ObjectPropertyName")
private var _CloudMoon: ImageVector? = null
