package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawShape24: ImageVector
    get() {
        if (_DrawShape24 != null) {
            return _DrawShape24!!
        }
        _DrawShape24 = ImageVector.Builder(
            name = "DrawShape24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.45f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(4.76f)
                curveToRelative(-0.93f, -0.08f, -1.9f, 0.24f, -2.61f, 0.95f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.57f)
                arcToRelative(3f, 3f, 0f, false, false, -1.42f, -1.13f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, -1.93f, 0.04f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, -0.82f, 0.4f)
                lineToRelative(-1.7f, 1.03f)
                curveToRelative(-0.46f, 0.28f, -0.9f, 0.37f, -1.3f, 0.34f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -0.9f, -0.32f)
                curveToRelative(-0.38f, -0.25f, -0.5f, -0.68f, -0.5f, -1f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(16.1f, 6.42f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.44f, 1.71f)
                curveToRelative(-0.35f, 0.17f, -0.7f, 0.2f, -1.13f, 0.1f)
                curveToRelative(-0.13f, -0.02f, -0.18f, -0.17f, -0.13f, -0.29f)
                curveToRelative(0.43f, -0.96f, -0.19f, -1.77f, -1.03f, -2.11f)
                curveToRelative(-0.95f, -0.38f, -2.22f, 0.51f, -3.29f, 1.27f)
                curveToRelative(-0.6f, 0.42f, -1.12f, 0.8f, -1.5f, 0.87f)
                curveToRelative(-0.52f, 0.12f, -1.16f, -0.12f, -1.63f, -0.38f)
                curveToRelative(-0.2f, -0.1f, -0.48f, 0.08f, -0.38f, 0.3f)
                curveToRelative(0.24f, 0.52f, 0.73f, 1.12f, 1.7f, 1.25f)
                curveToRelative(0.99f, 0.12f, 1.77f, -0.35f, 2.56f, -0.82f)
                curveToRelative(0.58f, -0.35f, 1.16f, -0.7f, 1.82f, -0.8f)
                curveToRelative(0.09f, -0.01f, 0.15f, 0.1f, 0.1f, 0.17f)
                curveToRelative(-0.24f, 0.48f, -0.35f, 1.37f, 0.22f, 1.82f)
                curveToRelative(0.85f, 0.66f, 3.24f, 0.29f, 3.83f, 0.09f)
                lineToRelative(0.15f, -0.03f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _DrawShape24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawShape24: ImageVector? = null
