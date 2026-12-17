package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Planet24: ImageVector
    get() {
        if (_Planet24 != null) {
            return _Planet24!!
        }
        _Planet24 = ImageVector.Builder(
            name = "Planet24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 9.75f)
                arcToRelative(9f, 9f, 0f, false, true, 16.63f, -2.04f)
                curveToRelative(-0.27f, 0f, -0.54f, 0.01f, -0.81f, 0.04f)
                curveToRelative(-2.06f, 0.2f, -4.67f, 1.01f, -7.92f, 2.7f)
                curveToRelative(-3f, 1.56f, -5.17f, 2.18f, -6.62f, 2.32f)
                curveToRelative(-0.73f, 0.06f, -1.22f, 0f, -1.53f, -0.08f)
                arcToRelative(9.13f, 9.13f, 0f, false, true, 0f, -1.4f)
                curveToRelative(-0.7f, 0.1f, -1.12f, 0.43f, -1.32f, 0.75f)
                curveToRelative(-0.23f, 0.38f, -0.2f, 0.8f, 0.12f, 1.12f)
                curveToRelative(0.2f, 0.22f, 0.58f, 0.44f, 1.19f, 0.56f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 1.96f, 0f)
                curveToRelative(1.6f, -0.2f, 3.79f, -0.89f, 6.67f, -2.39f)
                curveToRelative(2.97f, -1.54f, 5.33f, -2.3f, 7.17f, -2.54f)
                lineToRelative(0.37f, -0.05f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.1f, 0.08f)
                curveToRelative(0.83f, 0.16f, 1.5f, 0.5f, 1.96f, 0.97f)
                curveToRelative(0.83f, 0.86f, 0.88f, 2.04f, 0.31f, 2.96f)
                arcToRelative(3.43f, 3.43f, 0f, false, true, -2.84f, 1.5f)
                arcToRelative(9f, 9f, 0f, false, true, -16.63f, 2.04f)
                curveToRelative(0.26f, 0f, 0.53f, -0.01f, 0.8f, -0.04f)
                curveToRelative(2.06f, -0.2f, 4.67f, -1.01f, 7.91f, -2.7f)
                curveToRelative(3f, -1.56f, 5.17f, -2.18f, 6.62f, -2.32f)
                arcToRelative(4.44f, 4.44f, 0f, false, true, 1.55f, 0.08f)
                arcToRelative(9.11f, 9.11f, 0f, false, true, 0f, 1.4f)
                curveToRelative(0.7f, -0.1f, 1.12f, -0.43f, 1.32f, -0.75f)
                curveToRelative(0.23f, -0.38f, 0.2f, -0.8f, -0.12f, -1.12f)
                arcToRelative(2.21f, 2.21f, 0f, false, false, -1.34f, -0.58f)
                arcToRelative(5.32f, 5.32f, 0f, false, false, -1.5f, -0.02f)
                curveToRelative(-1.62f, 0.15f, -3.91f, 0.83f, -6.99f, 2.43f)
                curveToRelative(-3.17f, 1.65f, -5.66f, 2.4f, -7.54f, 2.58f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.18f, 0.04f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, -0.89f, -0.1f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -1.98f, -0.98f)
                arcToRelative(2.36f, 2.36f, 0f, false, true, -0.32f, -2.96f)
                arcToRelative(3.43f, 3.43f, 0f, false, true, 2.85f, -1.5f)
                close()
            }
        }.build()
        return _Planet24!!
    }

@Suppress("ObjectPropertyName")
private var _Planet24: ImageVector? = null
