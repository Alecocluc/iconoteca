package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Earth48: ImageVector
    get() {
        if (_Earth48 != null) {
            return _Earth48!!
        }
        _Earth48 = ImageVector.Builder(
            name = "Earth48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.2f, 6.52f)
                lineToRelative(0.8f, -0.02f)
                curveToRelative(3.45f, 0f, 6.67f, 1f, 9.38f, 2.73f)
                curveToRelative(-2f, 3.06f, -4.4f, 5.46f, -5.63f, 6.6f)
                curveToRelative(-0.97f, 0.9f, -0.97f, 2.39f, -0.15f, 3.31f)
                arcToRelative(10.61f, 10.61f, 0f, false, true, 2.73f, 7.35f)
                curveToRelative(-0.02f, 0.85f, 0.62f, 1.31f, 0.95f, 1.47f)
                curveToRelative(0.35f, 0.16f, 1.04f, 0.33f, 1.66f, -0.12f)
                curveToRelative(0.93f, -0.67f, 1.9f, -0.36f, 2.14f, -0.06f)
                curveToRelative(0.07f, 0.09f, 0.17f, 0.26f, 0.02f, 0.65f)
                curveToRelative(-0.17f, 0.46f, -0.66f, 1.18f, -1.85f, 2.07f)
                arcToRelative(5.43f, 5.43f, 0f, false, false, -2.13f, 2.84f)
                curveToRelative(-0.3f, 1.07f, -0.1f, 2.07f, 0.3f, 2.91f)
                arcToRelative(7.16f, 7.16f, 0f, false, false, 2.08f, 2.45f)
                arcToRelative(17.44f, 17.44f, 0f, false, true, -21.75f, -2.2f)
                verticalLineToRelative(-0.1f)
                curveToRelative(-0.25f, -2.82f, -0.04f, -4.44f, 0.3f, -5.38f)
                curveToRelative(0.32f, -0.84f, 0.74f, -1.12f, 1.19f, -1.28f)
                arcToRelative(4.71f, 4.71f, 0f, false, true, 1.31f, -0.26f)
                curveToRelative(0.28f, -0.03f, 0.6f, -0.07f, 0.88f, -0.12f)
                curveToRelative(0.89f, -0.15f, 2.05f, -0.51f, 2.69f, -1.8f)
                curveToRelative(0.55f, -1.1f, 0.5f, -2.25f, 0.36f, -3.22f)
                curveToRelative(-0.07f, -0.49f, -0.18f, -0.97f, -0.29f, -1.41f)
                lineToRelative(-0.04f, -0.18f)
                curveToRelative(-0.09f, -0.38f, -0.17f, -0.73f, -0.23f, -1.07f)
                curveToRelative(-0.15f, -0.8f, -0.13f, -1.27f, 0.01f, -1.58f)
                curveToRelative(0.1f, -0.23f, 0.38f, -0.6f, 1.42f, -0.9f)
                curveToRelative(2.33f, -0.66f, 3.98f, -1.65f, 5f, -2.95f)
                arcToRelative(5.66f, 5.66f, 0f, false, false, 1.11f, -4.27f)
                curveToRelative(-0.16f, -1.41f, -0.74f, -2.79f, -1.38f, -4f)
                curveToRelative(-0.28f, -0.5f, -0.57f, -1f, -0.87f, -1.46f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
            }
        }.build()
        return _Earth48!!
    }

@Suppress("ObjectPropertyName")
private var _Earth48: ImageVector? = null
