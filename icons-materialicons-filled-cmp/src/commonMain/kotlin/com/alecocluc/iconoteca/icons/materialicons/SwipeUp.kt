package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SwipeUp: ImageVector
    get() {
        if (_SwipeUp != null) {
            return _SwipeUp!!
        }
        _SwipeUp = ImageVector.Builder(
            name = "SwipeUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.06f, 5.56f)
                lineTo(1f, 4.5f)
                lineTo(4.5f, 1f)
                lineTo(8f, 4.5f)
                lineTo(6.94f, 5.56f)
                lineTo(5.32f, 3.94f)
                arcToRelative(10.457f, 10.457f, 0f, false, false, 1.88f, 8.99f)
                lineTo(6.13f, 14f)
                arcTo(11.974f, 11.974f, 0f, false, true, 3.5f, 6.5f)
                curveToRelative(0f, -0.92f, 0.1f, -1.82f, 0.3f, -2.68f)
                lineTo(2.06f, 5.56f)
                close()
                moveToRelative(11.79f, 6.06f)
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
        return _SwipeUp!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUp: ImageVector? = null
