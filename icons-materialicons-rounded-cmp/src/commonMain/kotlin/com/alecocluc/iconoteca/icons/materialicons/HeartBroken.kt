package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HeartBroken: ImageVector
    get() {
        if (_HeartBroken != null) {
            return _HeartBroken!!
        }
        _HeartBroken = ImageVector.Builder(
            name = "HeartBroken",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.57f, 3.95f)
                curveToRelative(-1.92f, -1.29f, -4.08f, -1.17f, -5.8f, -0.26f)
                lineTo(12f, 9f)
                horizontalLineToRelative(1.66f)
                curveToRelative(0.67f, 0f, 1.15f, 0.65f, 0.96f, 1.29f)
                lineToRelative(-1.82f, 6.07f)
                curveToRelative(-0.09f, 0.29f, -0.52f, 0.2f, -0.49f, -0.1f)
                lineTo(13f, 10f)
                horizontalLineToRelative(-1.67f)
                curveToRelative(-0.66f, 0f, -1.14f, -0.64f, -0.96f, -1.27f)
                lineToRelative(1.18f, -4.11f)
                curveToRelative(-1.85f, -1.73f, -4.84f, -2.3f, -7.28f, -0.58f)
                curveTo(2.82f, 5.07f, 2f, 6.7f, 2f, 8.49f)
                curveToRelative(-0.01f, 3.81f, 3.53f, 6.71f, 8.66f, 11.3f)
                curveToRelative(0.76f, 0.68f, 1.92f, 0.69f, 2.69f, 0.01f)
                curveToRelative(4.98f, -4.42f, 8.87f, -7.58f, 8.64f, -11.62f)
                curveToRelative(-0.09f, -1.73f, -0.99f, -3.26f, -2.42f, -4.23f)
                close()
            }
        }.build()
        return _HeartBroken!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken: ImageVector? = null
