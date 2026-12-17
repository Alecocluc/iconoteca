package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SwipeDown: ImageVector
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
                moveTo(3.8f, 12.18f)
                curveToRelative(-0.2f, -0.86f, -0.3f, -1.76f, -0.3f, -2.68f)
                curveToRelative(0f, -2.84f, 0.99f, -5.45f, 2.63f, -7.5f)
                lineTo(7.2f, 3.07f)
                arcToRelative(10.457f, 10.457f, 0f, false, false, -1.88f, 8.99f)
                lineToRelative(1.62f, -1.62f)
                lineTo(8f, 11.5f)
                lineTo(4.5f, 15f)
                lineTo(1f, 11.5f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(1.74f, 1.74f)
                close()
                moveToRelative(10.05f, -0.56f)
                lineToRelative(-2.68f, -5.37f)
                arcToRelative(1.498f, 1.498f, 0f, false, false, -2.01f, -0.67f)
                curveToRelative(-0.75f, 0.38f, -1.05f, 1.28f, -0.68f, 2.02f)
                lineToRelative(4.81f, 9.6f)
                lineToRelative(-3.24f, 0.8f)
                curveToRelative(-0.33f, 0.09f, -0.59f, 0.33f, -0.7f, 0.66f)
                lineTo(9f, 19.78f)
                lineToRelative(6.19f, 2.25f)
                curveToRelative(0.5f, 0.17f, 1.28f, 0.02f, 1.75f, -0.22f)
                lineToRelative(5.51f, -2.75f)
                curveToRelative(0.89f, -0.45f, 1.32f, -1.48f, 1f, -2.42f)
                lineToRelative(-1.43f, -4.27f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, -1.37f)
                horizontalLineToRelative(-4.56f)
                curveToRelative(-0.31f, 0f, -0.62f, 0.07f, -0.89f, 0.21f)
                lineToRelative(-0.82f, 0.41f)
            }
        }.build()
        return _SwipeDown!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown: ImageVector? = null
