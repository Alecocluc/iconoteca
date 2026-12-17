package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HeartStraight: ImageVector
    get() {
        if (_HeartStraight != null) {
            return _HeartStraight!!
        }
        _HeartStraight = ImageVector.Builder(
            name = "HeartStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.6f, 58.38f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -79.12f, -0.08f)
                lineTo(128f, 71.78f)
                lineTo(113.52f, 58.3f)
                arcToRelative(56f, 56f, 0f, false, false, -79.15f, 79.25f)
                lineToRelative(89.36f, 90.66f)
                arcToRelative(6f, 6f, 0f, false, false, 8.54f, 0f)
                lineToRelative(89.33f, -90.62f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, -79.21f)
                close()
                moveToRelative(-8.52f, 70.75f)
                lineTo(128f, 215.45f)
                lineTo(42.89f, 129.1f)
                arcToRelative(44f, 44f, 0f, false, true, 62.22f, -62.23f)
                arcToRelative(1.07f, 1.07f, 0f, false, false, 0.16f, 0.14f)
                lineToRelative(18.64f, 17.36f)
                arcToRelative(6f, 6f, 0f, false, false, 8.18f, 0f)
                lineTo(150.73f, 67f)
                arcToRelative(1.07f, 1.07f, 0f, false, false, 0.16f, -0.14f)
                arcToRelative(44f, 44f, 0f, true, true, 62.19f, 62.26f)
                close()
            }
        }.build()
        return _HeartStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraight: ImageVector? = null
