package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PushPin: ImageVector
    get() {
        if (_PushPin != null) {
            return _PushPin!!
        }
        _PushPin = ImageVector.Builder(
            name = "PushPin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.91f, 82.79f)
                lineTo(173.22f, 22.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.81f, 0f)
                lineTo(98.93f, 76.77f)
                curveToRelative(-9.52f, -3.25f, -34f, -8.34f, -59.71f, 12.41f)
                arcTo(14f, 14f, 0f, false, false, 38.1f, 110f)
                lineToRelative(49.71f, 49.71f)
                lineToRelative(-44.05f, 44f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(44.05f, -44.05f)
                lineTo(146f, 217.89f)
                arcToRelative(14f, 14f, 0f, false, false, 9.9f, 4.11f)
                quadToRelative(0.49f, 0f, 1f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 10.19f, -5.54f)
                curveToRelative(19.72f, -26.21f, 17.15f, -47.23f, 12.46f, -59.3f)
                lineToRelative(54.37f, -54.55f)
                arcTo(14f, 14f, 0f, false, false, 233.91f, 82.79f)
                close()
                moveTo(225.42f, 94.1f)
                horizontalLineToRelative(0f)
                lineToRelative(-57.27f, 57.46f)
                arcToRelative(6f, 6f, 0f, false, false, -1.11f, 6.92f)
                curveToRelative(9.94f, 19.88f, -1.71f, 40.32f, -9.54f, 50.72f)
                arcToRelative(2f, 2f, 0f, false, true, -3f, 0.2f)
                lineTo(46.58f, 101.51f)
                arcToRelative(2f, 2f, 0f, false, true, 0.18f, -3f)
                curveToRelative(12.5f, -10.09f, 24.5f, -12.76f, 33.7f, -12.76f)
                arcToRelative(42.13f, 42.13f, 0f, false, true, 17.25f, 3.41f)
                arcTo(6f, 6f, 0f, false, false, 104.64f, 88f)
                lineTo(161.9f, 30.59f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(60.69f, 60.68f)
                arcTo(2f, 2f, 0f, false, true, 225.42f, 94.1f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
