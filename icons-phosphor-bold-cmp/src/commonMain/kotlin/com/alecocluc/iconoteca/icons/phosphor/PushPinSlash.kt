package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PushPinSlash: ImageVector
    get() {
        if (_PushPinSlash != null) {
            return _PushPinSlash!!
        }
        _PushPinSlash = ImageVector.Builder(
            name = "PushPinSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(60f, 71f)
                arcTo(76f, 76f, 0f, false, false, 35.46f, 84.51f)
                arcToRelative(20f, 20f, 0f, false, false, -1.6f, 29.73f)
                lineToRelative(45.46f, 45.47f)
                lineToRelative(-39.8f, 39.8f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(39.8f, -39.81f)
                lineToRelative(45.47f, 45.46f)
                arcTo(20f, 20f, 0f, false, false, 155.9f, 228f)
                curveToRelative(0.47f, 0f, 0.94f, 0f, 1.41f, -0.05f)
                arcTo(20f, 20f, 0f, false, false, 171.87f, 220f)
                arcToRelative(97.47f, 97.47f, 0f, false, false, 9.54f, -15.46f)
                lineToRelative(17.72f, 19.49f)
                arcToRelative(12f, 12f, 0f, true, false, 17.76f, -16.14f)
                close()
                moveToRelative(98.49f, 169.88f)
                lineTo(54.08f, 100.52f)
                curveTo(62f, 95f, 70.31f, 92.12f, 78.91f, 91.83f)
                lineToRelative(84.51f, 93f)
                arcTo(62f, 62f, 0f, false, true, 155.37f, 201.81f)
                close()
                moveToRelative(82.78f, -95f)
                lineToRelative(-39f, 39.11f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -16.95f)
                lineToRelative(36.19f, -36.3f)
                lineToRelative(-55f, -55f)
                lineTo(130.59f, 70.5f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -16.94f)
                lineToRelative(35.57f, -35.69f)
                arcToRelative(20f, 20f, 0f, false, true, 28.3f, 0f)
                lineToRelative(60.69f, 60.68f)
                arcTo(20f, 20f, 0f, false, true, 238.15f, 106.83f)
                close()
            }
        }.build()
        return _PushPinSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSlash: ImageVector? = null
