package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Unite: ImageVector
    get() {
        if (_Unite != null) {
            return _Unite!!
        }
        _Unite = ImageVector.Builder(
            name = "Unite",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.63f, 81.37f)
                arcToRelative(80f, 80f, 0f, true, false, -93.26f, 93.26f)
                arcToRelative(80f, 80f, 0f, true, false, 93.26f, -93.26f)
                close()
                moveTo(224f, 160f)
                curveToRelative(0f, 1.52f, -0.07f, 3f, -0.18f, 4.51f)
                lineToRelative(-50f, -50f)
                arcTo(80f, 80f, 0f, false, false, 176f, 98f)
                arcTo(64.11f, 64.11f, 0f, false, true, 224f, 160f)
                close()
                moveTo(45.47f, 56.79f)
                lineTo(98.09f, 109.4f)
                arcToRelative(80.5f, 80.5f, 0f, false, false, -9.93f, 15.44f)
                lineTo(36.3f, 73f)
                arcTo(64f, 64f, 0f, false, true, 45.47f, 56.79f)
                close()
                moveTo(73f, 36.3f)
                lineToRelative(51.86f, 51.86f)
                arcToRelative(80.5f, 80.5f, 0f, false, false, -15.44f, 9.93f)
                lineTo(56.79f, 45.47f)
                arcTo(64f, 64f, 0f, false, true, 73f, 36.3f)
                close()
                moveToRelative(61.46f, 110.83f)
                lineToRelative(-25.57f, -25.57f)
                arcToRelative(64.65f, 64.65f, 0f, false, true, 12.69f, -12.69f)
                lineToRelative(25.57f, 25.57f)
                arcTo(64.65f, 64.65f, 0f, false, true, 134.44f, 147.13f)
                close()
                moveTo(155.31f, 120f)
                lineTo(136f, 100.69f)
                arcTo(63.48f, 63.48f, 0f, false, true, 160f, 96f)
                arcTo(63.48f, 63.48f, 0f, false, true, 155.31f, 120f)
                close()
                moveToRelative(-54.62f, 16f)
                lineTo(120f, 155.31f)
                arcTo(63.48f, 63.48f, 0f, false, true, 96f, 160f)
                arcTo(63.48f, 63.48f, 0f, false, true, 100.69f, 136f)
                close()
                moveToRelative(45.91f, 21.91f)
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
                moveTo(158f, 80.05f)
                arcToRelative(80f, 80f, 0f, false, false, -16.49f, 2.13f)
                lineToRelative(-50f, -50f)
                curveTo(93f, 32.07f, 94.48f, 32f, 96f, 32f)
                arcTo(64.11f, 64.11f, 0f, false, true, 158f, 80.05f)
                close()
                moveTo(32f, 96f)
                curveToRelative(0f, -1.52f, 0.07f, -3f, 0.18f, -4.51f)
                lineToRelative(50f, 50f)
                arcTo(80f, 80f, 0f, false, false, 80.05f, 158f)
                arcTo(64.11f, 64.11f, 0f, false, true, 32f, 96f)
                close()
                moveTo(98f, 176f)
                arcToRelative(80f, 80f, 0f, false, false, 16.49f, -2.13f)
                lineToRelative(50f, 50f)
                curveToRelative(-1.49f, 0.11f, -3f, 0.18f, -4.51f, 0.18f)
                arcTo(64.11f, 64.11f, 0f, false, true, 98f, 176f)
                close()
            }
        }.build()
        return _Unite!!
    }

@Suppress("ObjectPropertyName")
private var _Unite: ImageVector? = null
