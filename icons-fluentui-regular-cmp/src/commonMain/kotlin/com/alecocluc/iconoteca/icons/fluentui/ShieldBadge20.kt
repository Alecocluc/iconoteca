package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldBadge20: ImageVector
    get() {
        if (_ShieldBadge20 != null) {
            return _ShieldBadge20!!
        }
        _ShieldBadge20 = ImageVector.Builder(
            name = "ShieldBadge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.57f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, -1f, -0.82f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                close()
                moveToRelative(12.53f, 1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.95f, 0.02f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, 0.45f, 0.5f)
                curveToRelative(0.4f, 0.3f, 1.16f, 0.65f, 2.57f, 0.65f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.03f, -0.13f, 2.14f, -0.7f, 3.12f)
                arcToRelative(5.35f, 5.35f, 0f, false, true, -3.14f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                arcToRelative(5.35f, 5.35f, 0f, false, true, -3.15f, -2.35f)
                arcTo(6.19f, 6.19f, 0f, false, true, 11f, 12.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                curveToRelative(1.41f, 0f, 2.18f, -0.35f, 2.57f, -0.65f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, 0.46f, -0.52f)
                close()
                moveToRelative(0.94f, 0f)
                verticalLineToRelative(0.01f)
                close()
                moveToRelative(0f, 0f)
                close()
                moveToRelative(-0.94f, 0f)
                verticalLineToRelative(0.01f)
                close()
                moveToRelative(0.15f, 1.32f)
                curveToRelative(-0.54f, 0.4f, -1.38f, 0.76f, -2.68f, 0.84f)
                verticalLineToRelative(1.51f)
                curveToRelative(0f, 0.97f, 0.12f, 1.86f, 0.56f, 2.63f)
                arcTo(4.27f, 4.27f, 0f, false, false, 15f, 16.97f)
                arcToRelative(4.27f, 4.27f, 0f, false, false, 2.44f, -1.84f)
                curveToRelative(0.44f, -0.77f, 0.56f, -1.66f, 0.56f, -2.63f)
                verticalLineToRelative(-1.51f)
                arcToRelative(4.81f, 4.81f, 0f, false, true, -2.68f, -0.84f)
                lineTo(15f, 9.87f)
                curveToRelative(-0.1f, 0.09f, -0.2f, 0.19f, -0.32f, 0.28f)
                close()
                moveToRelative(-0.15f, -1.32f)
            }
        }.build()
        return _ShieldBadge20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldBadge20: ImageVector? = null
