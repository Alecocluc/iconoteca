package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NavigationArrow: ImageVector
    get() {
        if (_NavigationArrow != null) {
            return _NavigationArrow!!
        }
        _NavigationArrow = ImageVector.Builder(
            name = "NavigationArrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.7f, 94.46f)
                lineTo(54.81f, 29.21f)
                lineToRelative(-0.25f, -0.09f)
                arcTo(20f, 20f, 0f, false, false, 29.12f, 54.56f)
                lineToRelative(0.09f, 0.25f)
                lineTo(94.46f, 230.7f)
                arcTo(20f, 20f, 0f, false, false, 113.3f, 244f)
                horizontalLineToRelative(0.35f)
                arcToRelative(20f, 20f, 0f, false, false, 18.77f, -14.12f)
                lineToRelative(22.93f, -74.53f)
                lineToRelative(74.53f, -22.93f)
                arcToRelative(20f, 20f, 0f, false, false, 0.82f, -38f)
                close()
                moveTo(146.27f, 133f)
                arcTo(20f, 20f, 0f, false, false, 133f, 146.27f)
                lineTo(113f, 211.55f)
                lineTo(54.8f, 54.8f)
                lineTo(211.55f, 113f)
                close()
            }
        }.build()
        return _NavigationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationArrow: ImageVector? = null
