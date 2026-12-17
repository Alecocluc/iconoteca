package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrawShape24: ImageVector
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
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.98f)
                curveToRelative(0.48f, -0.19f, 1f, -0.26f, 1.5f, -0.22f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(6.95f, 15.57f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, true, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                lineToRelative(-0.15f, 0.03f)
                curveToRelative(-0.59f, 0.2f, -2.98f, 0.57f, -3.82f, -0.1f)
                curveToRelative(-0.58f, -0.44f, -0.47f, -1.33f, -0.22f, -1.81f)
                curveToRelative(0.04f, -0.08f, -0.02f, -0.18f, -0.1f, -0.17f)
                curveToRelative(-0.67f, 0.1f, -1.25f, 0.45f, -1.83f, 0.8f)
                curveToRelative(-0.79f, 0.47f, -1.57f, 0.94f, -2.55f, 0.82f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -1.71f, -1.26f)
                curveToRelative(-0.1f, -0.21f, 0.18f, -0.4f, 0.38f, -0.29f)
                curveToRelative(0.47f, 0.26f, 1.11f, 0.5f, 1.64f, 0.38f)
                curveToRelative(0.37f, -0.08f, 0.9f, -0.45f, 1.5f, -0.87f)
                curveToRelative(1.06f, -0.76f, 2.33f, -1.65f, 3.28f, -1.27f)
                curveToRelative(0.84f, 0.34f, 1.46f, 1.15f, 1.03f, 2.11f)
                curveToRelative(-0.05f, 0.12f, 0f, 0.27f, 0.13f, 0.3f)
                curveToRelative(0.42f, 0.1f, 0.78f, 0.06f, 1.13f, -0.1f)
                lineToRelative(0.43f, -1.72f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                close()
            }
        }.build()
        return _DrawShape24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawShape24: ImageVector? = null
