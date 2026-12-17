package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawShape20: ImageVector
    get() {
        if (_DrawShape20 != null) {
            return _DrawShape20!!
        }
        _DrawShape20 = ImageVector.Builder(
            name = "DrawShape20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                curveToRelative(-0.69f, 0.03f, -1.37f, 0.31f, -1.9f, 0.84f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -0.8f, 1.31f)
                curveToRelative(-0.16f, -0.19f, -0.39f, -0.35f, -0.67f, -0.47f)
                curveToRelative(-0.99f, -0.4f, -2.05f, -0.1f, -2.75f, 0.16f)
                arcToRelative(12f, 12f, 0f, false, false, -0.41f, 0.15f)
                curveToRelative(-0.38f, 0.19f, -0.72f, 0.31f, -1.01f, 0.4f)
                arcTo(1.2f, 1.2f, 0f, false, true, 3.47f, 16f)
                curveToRelative(-0.3f, -0.26f, -0.47f, -0.64f, -0.47f, -1.05f)
                verticalLineTo(6f)
                close()
                moveToRelative(7.98f, 9.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.22f, 0.3f)
                curveToRelative(-1.12f, 0.33f, -2.8f, 0.23f, -3.31f, -0.18f)
                arcToRelative(1.05f, 1.05f, 0f, false, true, -0.32f, -1.24f)
                curveToRelative(0.04f, -0.08f, -0.02f, -0.18f, -0.1f, -0.17f)
                curveToRelative(-0.5f, 0.07f, -0.9f, 0.25f, -1.3f, 0.43f)
                curveToRelative(-0.6f, 0.25f, -1.16f, 0.5f, -1.98f, 0.4f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -1.33f, -0.82f)
                curveToRelative(-0.12f, -0.2f, 0.15f, -0.4f, 0.36f, -0.28f)
                curveToRelative(0.37f, 0.18f, 0.83f, 0.33f, 1.22f, 0.24f)
                curveToRelative(0.25f, -0.05f, 0.57f, -0.19f, 0.94f, -0.34f)
                curveToRelative(0.88f, -0.37f, 2f, -0.85f, 2.86f, -0.5f)
                curveToRelative(0.64f, 0.26f, 0.59f, 0.98f, 0.4f, 1.33f)
                curveToRelative(-0.03f, 0.07f, 0f, 0.16f, 0.07f, 0.18f)
                curveToRelative(0.27f, 0.06f, 0.65f, 0.1f, 1.11f, 0.09f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.03f, -0.14f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _DrawShape20!!
    }

@Suppress("ObjectPropertyName")
private var _DrawShape20: ImageVector? = null
