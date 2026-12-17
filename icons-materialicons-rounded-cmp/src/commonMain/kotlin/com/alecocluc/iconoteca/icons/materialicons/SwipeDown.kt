package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeDown: ImageVector
    get() {
        if (_SwipeDown != null) {
            return _SwipeDown!!
        }
        _SwipeDown = ImageVector.Builder(
            name = "SwipeDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.83f, 19.1f)
                curveToRelative(-0.26f, -0.6f, 0.09f, -1.28f, 0.73f, -1.41f)
                lineToRelative(3.58f, -0.71f)
                lineToRelative(-4.35f, -9.81f)
                curveToRelative(-0.34f, -0.76f, 0f, -1.64f, 0.76f, -1.98f)
                curveToRelative(0.76f, -0.34f, 1.64f, 0f, 1.98f, 0.76f)
                lineToRelative(2.43f, 5.49f)
                lineToRelative(0.84f, -0.37f)
                curveToRelative(0.28f, -0.13f, 0.59f, -0.18f, 0.9f, -0.17f)
                lineToRelative(4.56f, 0.21f)
                arcToRelative(2f, 2f, 0f, false, true, 1.83f, 1.45f)
                lineToRelative(1.23f, 4.33f)
                curveToRelative(0.27f, 0.96f, -0.2f, 1.97f, -1.11f, 2.37f)
                lineToRelative(-5.63f, 2.49f)
                curveToRelative(-0.48f, 0.21f, -1.26f, 0.33f, -1.76f, 0.14f)
                lineToRelative(-5.45f, -2.27f)
                arcToRelative(0.952f, 0.952f, 0f, false, true, -0.54f, -0.52f)
                close()
                moveTo(5.59f, 2.73f)
                arcTo(11.924f, 11.924f, 0f, false, false, 3.5f, 9.5f)
                curveToRelative(0f, 0.92f, 0.1f, 1.82f, 0.3f, 2.68f)
                lineToRelative(-1.19f, -1.19f)
                curveToRelative(-0.29f, -0.29f, -0.77f, -0.32f, -1.07f, -0.04f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.02f, 1.08f)
                lineToRelative(2.26f, 2.26f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.24f, -2.24f)
                curveToRelative(0.29f, -0.29f, 0.32f, -0.77f, 0.04f, -1.07f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -1.08f, -0.02f)
                lineTo(5.3f, 12.05f)
                curveToRelative(-0.19f, -0.81f, -0.3f, -1.67f, -0.3f, -2.55f)
                curveToRelative(0f, -2.2f, 0.68f, -4.24f, 1.83f, -5.93f)
                curveToRelative(0.2f, -0.3f, 0.17f, -0.7f, -0.09f, -0.95f)
                arcToRelative(0.745f, 0.745f, 0f, false, false, -1.15f, 0.11f)
                close()
            }
        }.build()
        return _SwipeDown!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown: ImageVector? = null
