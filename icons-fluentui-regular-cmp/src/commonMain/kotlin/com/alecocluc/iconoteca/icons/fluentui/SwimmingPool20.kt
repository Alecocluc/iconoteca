package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwimmingPool20: ImageVector
    get() {
        if (_SwimmingPool20 != null) {
            return _SwimmingPool20!!
        }
        _SwimmingPool20 = ImageVector.Builder(
            name = "SwimmingPool20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(5.05f)
                curveToRelative(0.32f, 0.03f, 0.65f, 0.1f, 1f, 0.19f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                curveToRelative(0.37f, 0f, 0.7f, -0.03f, 1f, -0.09f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                close()
                moveToRelative(8.08f, 9f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, -3.83f, -1.08f)
                curveToRelative(-3.42f, -1.97f, -5.32f, -0.15f, -5.39f, -0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, 0f, -0.7f)
                curveToRelative(0.1f, -0.1f, 2.48f, -2.46f, 6.6f, -0.1f)
                arcToRelative(6f, 6f, 0f, false, false, 6.45f, 0.05f)
                curveToRelative(0.22f, -0.16f, 0.53f, -0.11f, 0.7f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.7f)
                arcToRelative(6.65f, 6.65f, 0f, false, true, -3.72f, 1.1f)
                verticalLineTo(14f)
                close()
                moveToRelative(-3.83f, 1.92f)
                arcTo(7.6f, 7.6f, 0f, false, false, 13.08f, 17f)
                verticalLineToRelative(-0.01f)
                arcToRelative(6.65f, 6.65f, 0f, false, false, 3.71f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.11f, -0.7f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.7f, -0.1f)
                arcToRelative(6f, 6f, 0f, false, true, -6.44f, -0.04f)
                curveToRelative(-4.13f, -2.37f, -6.5f, 0f, -6.61f, 0.1f)
                curveToRelative(-0.2f, 0.19f, -0.2f, 0.5f, 0f, 0.7f)
                curveToRelative(0.2f, 0.19f, 0.52f, 0.18f, 0.71f, 0f)
                curveToRelative(0.07f, -0.08f, 1.97f, -1.9f, 5.39f, 0.07f)
                close()
            }
        }.build()
        return _SwimmingPool20!!
    }

@Suppress("ObjectPropertyName")
private var _SwimmingPool20: ImageVector? = null
