package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fire20: ImageVector
    get() {
        if (_Fire20 != null) {
            return _Fire20!!
        }
        _Fire20 = ImageVector.Builder(
            name = "Fire20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11.75f)
                curveToRelative(0f, -0.54f, 0.06f, -1.07f, 0.19f, -1.59f)
                arcToRelative(5.81f, 5.81f, 0f, false, true, 0.86f, -1.93f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, 0.18f, -0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0f)
                curveToRelative(0.08f, 0.04f, 0.14f, 0.1f, 0.18f, 0.17f)
                lineToRelative(1.04f, 1.7f)
                curveToRelative(0.05f, 0.08f, 0.1f, 0.14f, 0.19f, 0.18f)
                curveToRelative(0.08f, 0.04f, 0.16f, 0.06f, 0.26f, 0.07f)
                curveToRelative(0.18f, 0f, 0.32f, -0.07f, 0.42f, -0.2f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, 0.06f, -0.82f)
                curveToRelative(-0.21f, -0.46f, -0.39f, -0.91f, -0.52f, -1.36f)
                arcToRelative(4.92f, 4.92f, 0f, false, true, 0.12f, -3.17f)
                curveToRelative(0.22f, -0.5f, 0.52f, -0.92f, 0.92f, -1.27f)
                curveToRelative(0.39f, -0.35f, 0.84f, -0.64f, 1.36f, -0.86f)
                arcTo(8.09f, 8.09f, 0f, false, true, 11.5f, 2f)
                curveToRelative(0.12f, 0f, 0.23f, 0.04f, 0.32f, 0.12f)
                curveToRelative(0.12f, 0.1f, 0.18f, 0.23f, 0.18f, 0.38f)
                curveToRelative(0f, 0.78f, 0.13f, 1.53f, 0.4f, 2.23f)
                curveToRelative(0.26f, 0.71f, 0.63f, 1.38f, 1.1f, 2f)
                lineToRelative(0.87f, 1.13f)
                curveToRelative(0.29f, 0.38f, 0.56f, 0.78f, 0.8f, 1.19f)
                curveToRelative(0.25f, 0.4f, 0.44f, 0.84f, 0.6f, 1.28f)
                curveToRelative(0.15f, 0.44f, 0.22f, 0.91f, 0.23f, 1.42f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.8f, 3.1f)
                arcToRelative(6.57f, 6.57f, 0f, false, true, -2.12f, 2.27f)
                arcToRelative(5.74f, 5.74f, 0f, false, true, -4.71f, 0.65f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, -1.44f, -0.64f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -2.13f, -2.27f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, -0.8f, -3.1f)
                close()
            }
        }.build()
        return _Fire20!!
    }

@Suppress("ObjectPropertyName")
private var _Fire20: ImageVector? = null
