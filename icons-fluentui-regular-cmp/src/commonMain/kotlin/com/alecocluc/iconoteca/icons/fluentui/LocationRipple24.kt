package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationRipple24: ImageVector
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
                moveTo(12f, 3.5f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                curveToRelative(0f, 1.41f, 0.8f, 2.95f, 1.94f, 4.38f)
                arcToRelative(23f, 23f, 0f, false, false, 3.43f, 3.4f)
                curveToRelative(0.37f, 0.3f, 0.89f, 0.3f, 1.26f, 0f)
                arcToRelative(23f, 23f, 0f, false, false, 3.43f, -3.4f)
                curveTo(17.2f, 12.45f, 18f, 10.91f, 18f, 9.5f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(-7.5f, 6f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                curveToRelative(0f, 1.93f, -1.06f, 3.8f, -2.27f, 5.32f)
                arcToRelative(24.49f, 24.49f, 0f, false, true, -3.65f, 3.62f)
                curveToRelative(-0.93f, 0.75f, -2.23f, 0.75f, -3.16f, 0f)
                curveToRelative(-0.97f, -0.8f, -2.43f, -2.09f, -3.65f, -3.62f)
                curveTo(5.57f, 13.3f, 4.5f, 11.43f, 4.5f, 9.5f)
                close()
                moveTo(12f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(9f, 9.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(8.68f, 6.35f)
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
                arcToRelative(6.37f, 6.37f, 0f, false, false, -2.43f, -1.34f)
                close()
            }
        }.build()
        return _LocationRipple24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple24: ImageVector? = null
