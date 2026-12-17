package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Subtract: ImageVector
    get() {
        if (_Subtract != null) {
            return _Subtract!!
        }
        _Subtract = ImageVector.Builder(
            name = "Subtract",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.63f, 81.35f)
                arcToRelative(80f, 80f, 0f, true, false, -93.28f, 93.28f)
                arcToRelative(80f, 80f, 0f, true, false, 93.28f, -93.28f)
                close()
                moveTo(224f, 160f)
                curveToRelative(0f, 1.52f, -0.07f, 3f, -0.18f, 4.51f)
                lineToRelative(-50f, -50f)
                arcTo(80.14f, 80.14f, 0f, false, false, 176f, 98f)
                arcTo(63.81f, 63.81f, 0f, false, true, 224f, 160f)
                close()
                moveToRelative(-77.4f, -2.09f)
                lineToRelative(52.61f, 52.62f)
                arcTo(64f, 64f, 0f, false, true, 183f, 219.7f)
                lineToRelative(-51.86f, -51.86f)
                arcTo(80.5f, 80.5f, 0f, false, false, 146.6f, 157.91f)
                close()
                moveToRelative(11.31f, -11.31f)
                arcToRelative(80.5f, 80.5f, 0f, false, false, 9.93f, -15.44f)
                lineTo(219.7f, 183f)
                arcToRelative(64f, 64f, 0f, false, true, -9.17f, 16.19f)
                close()
                moveTo(32f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 32f, 96f)
                close()
                moveTo(98f, 176f)
                arcToRelative(80.14f, 80.14f, 0f, false, false, 16.5f, -2.13f)
                lineToRelative(50f, 50f)
                curveToRelative(-1.49f, 0.11f, -3f, 0.18f, -4.51f, 0.18f)
                arcTo(63.81f, 63.81f, 0f, false, true, 98f, 176f)
                close()
            }
        }.build()
        return _Subtract!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract: ImageVector? = null
