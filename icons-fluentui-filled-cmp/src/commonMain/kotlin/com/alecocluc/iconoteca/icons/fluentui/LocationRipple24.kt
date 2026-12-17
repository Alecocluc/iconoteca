package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationRipple24: ImageVector
    get() {
        if (_LocationRipple24 != null) {
            return _LocationRipple24!!
        }
        _LocationRipple24 = ImageVector.Builder(
            name = "LocationRipple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -7.5f, 7.5f)
                curveToRelative(0f, 1.93f, 1.06f, 3.8f, 2.27f, 5.32f)
                arcToRelative(24.49f, 24.49f, 0f, false, false, 3.65f, 3.62f)
                curveToRelative(0.93f, 0.75f, 2.23f, 0.75f, 3.16f, 0f)
                curveToRelative(0.97f, -0.8f, 2.43f, -2.09f, 3.65f, -3.62f)
                curveToRelative(1.2f, -1.52f, 2.27f, -3.39f, 2.27f, -5.32f)
                arcTo(7.5f, 7.5f, 0f, false, false, 12f, 2f)
                close()
                moveToRelative(2.5f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(3.18f, 6.35f)
                curveToRelative(-0.36f, 0.43f, -0.74f, 0.84f, -1.11f, 1.22f)
                curveToRelative(0.35f, 0.1f, 0.69f, 0.21f, 0.99f, 0.33f)
                curveToRelative(0.7f, 0.27f, 1.2f, 0.58f, 1.53f, 0.88f)
                curveToRelative(0.32f, 0.3f, 0.41f, 0.55f, 0.41f, 0.72f)
                curveToRelative(0f, 0.17f, -0.09f, 0.41f, -0.41f, 0.72f)
                curveToRelative(-0.32f, 0.3f, -0.84f, 0.6f, -1.53f, 0.88f)
                curveToRelative(-1.39f, 0.55f, -3.35f, 0.9f, -5.56f, 0.9f)
                curveToRelative(-2.2f, 0f, -4.17f, -0.35f, -5.56f, -0.9f)
                curveToRelative(-0.7f, -0.27f, -1.2f, -0.58f, -1.53f, -0.88f)
                curveToRelative(-0.32f, -0.3f, -0.41f, -0.55f, -0.41f, -0.72f)
                curveToRelative(0f, -0.17f, 0.09f, -0.41f, 0.4f, -0.72f)
                curveToRelative(0.33f, -0.3f, 0.85f, -0.6f, 1.54f, -0.88f)
                curveToRelative(0.3f, -0.12f, 0.64f, -0.23f, 1f, -0.33f)
                curveToRelative(-0.38f, -0.38f, -0.76f, -0.8f, -1.12f, -1.22f)
                lineToRelative(-0.43f, 0.15f)
                curveToRelative(-0.8f, 0.32f, -1.5f, 0.71f, -2f, 1.19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 19f)
                curveToRelative(0f, 0.73f, 0.38f, 1.34f, 0.89f, 1.81f)
                curveToRelative(0.5f, 0.48f, 1.2f, 0.87f, 2f, 1.19f)
                curveToRelative(1.6f, 0.63f, 3.76f, 1f, 6.11f, 1f)
                curveToRelative(2.35f, 0f, 4.5f, -0.37f, 6.1f, -1f)
                curveToRelative(0.8f, -0.32f, 1.5f, -0.71f, 2.01f, -1.19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21f, 19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.89f, -1.81f)
                arcToRelative(6.38f, 6.38f, 0f, false, false, -2.43f, -1.34f)
                close()
            }
        }.build()
        return _LocationRipple24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple24: ImageVector? = null
