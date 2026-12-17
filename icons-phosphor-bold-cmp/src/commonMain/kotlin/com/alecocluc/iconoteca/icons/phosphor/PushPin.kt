package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PushPin: ImageVector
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
                moveTo(238.15f, 78.54f)
                lineTo(177.46f, 17.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.3f, 0f)
                lineTo(97.2f, 70f)
                curveToRelative(-12.43f, -3.33f, -36.68f, -5.72f, -61.74f, 14.5f)
                arcToRelative(20f, 20f, 0f, false, false, -1.6f, 29.73f)
                lineToRelative(45.46f, 45.47f)
                lineToRelative(-39.8f, 39.8f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(39.8f, -39.81f)
                lineToRelative(45.47f, 45.46f)
                arcTo(20f, 20f, 0f, false, false, 155.91f, 228f)
                curveToRelative(0.46f, 0f, 0.93f, 0f, 1.4f, -0.05f)
                arcTo(20f, 20f, 0f, false, false, 171.87f, 220f)
                curveToRelative(4.69f, -6.23f, 11f, -16.13f, 14.44f, -28f)
                reflectiveCurveToRelative(3.45f, -22.88f, 0.16f, -33.4f)
                lineToRelative(51.7f, -51.87f)
                arcTo(20f, 20f, 0f, false, false, 238.15f, 78.54f)
                close()
                moveToRelative(-74.26f, 68.79f)
                arcToRelative(12f, 12f, 0f, false, false, -2.23f, 13.84f)
                curveToRelative(3.43f, 6.86f, 6.9f, 21f, -6.28f, 40.65f)
                lineTo(54.08f, 100.53f)
                curveToRelative(21.09f, -14.59f, 39.53f, -6.64f, 41f, -6f)
                arcToRelative(11.67f, 11.67f, 0f, false, false, 13.81f, -2.29f)
                lineToRelative(54.43f, -54.61f)
                lineToRelative(55f, 55f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
