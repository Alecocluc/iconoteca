package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddStarburst48: ImageVector
    get() {
        if (_AddStarburst48 != null) {
            return _AddStarburst48!!
        }
        _AddStarburst48 = ImageVector.Builder(
            name = "AddStarburst48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(-0.07f, -12.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.36f, 0f)
                lineToRelative(-3.4f, 4.36f)
                lineToRelative(-5.1f, -2.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, 1.18f)
                lineToRelative(-0.75f, 5.47f)
                lineToRelative(-5.47f, 0.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.18f, 2.06f)
                lineToRelative(2.08f, 5.1f)
                lineToRelative(-4.36f, 3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.36f)
                lineToRelative(4.36f, 3.4f)
                lineToRelative(-2.08f, 5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.18f, 2.06f)
                lineToRelative(5.47f, 0.75f)
                lineToRelative(0.75f, 5.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.06f, 1.18f)
                lineToRelative(5.1f, -2.08f)
                lineToRelative(3.4f, 4.36f)
                curveToRelative(0.6f, 0.77f, 1.76f, 0.77f, 2.36f, 0f)
                lineToRelative(3.4f, -4.36f)
                lineToRelative(5.1f, 2.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.06f, -1.18f)
                lineToRelative(0.75f, -5.47f)
                lineToRelative(5.47f, -0.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.18f, -2.06f)
                lineToRelative(-2.08f, -5.1f)
                lineToRelative(4.36f, -3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.36f)
                lineToRelative(-4.36f, -3.4f)
                lineToRelative(2.08f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.18f, -2.06f)
                lineToRelative(-5.47f, -0.75f)
                lineToRelative(-0.75f, -5.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, -1.18f)
                lineToRelative(-5.1f, 2.08f)
                lineToRelative(-3.4f, -4.36f)
                close()
                moveToRelative(-3.9f, 6.04f)
                lineTo(24f, 5.13f)
                lineToRelative(2.71f, 3.5f)
                curveToRelative(0.62f, 0.79f, 1.7f, 1.07f, 2.63f, 0.7f)
                lineToRelative(4.1f, -1.67f)
                lineToRelative(0.6f, 4.38f)
                curveToRelative(0.14f, 1f, 0.92f, 1.78f, 1.92f, 1.92f)
                lineToRelative(4.38f, 0.6f)
                lineToRelative(-1.66f, 4.1f)
                curveToRelative(-0.38f, 0.93f, -0.1f, 2f, 0.7f, 2.63f)
                lineTo(42.87f, 24f)
                lineToRelative(-3.5f, 2.71f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -0.7f, 2.63f)
                lineToRelative(1.67f, 4.1f)
                lineToRelative(-4.38f, 0.6f)
                curveToRelative(-1f, 0.14f, -1.78f, 0.92f, -1.92f, 1.92f)
                lineToRelative(-0.6f, 4.38f)
                lineToRelative(-4.1f, -1.66f)
                curveToRelative(-0.93f, -0.38f, -2f, -0.1f, -2.63f, 0.7f)
                lineTo(24f, 42.87f)
                lineToRelative(-2.71f, -3.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.63f, -0.7f)
                lineToRelative(-4.1f, 1.67f)
                lineToRelative(-0.6f, -4.38f)
                curveToRelative(-0.14f, -1f, -0.92f, -1.78f, -1.92f, -1.92f)
                lineToRelative(-4.38f, -0.6f)
                lineToRelative(1.66f, -4.1f)
                curveToRelative(0.38f, -0.93f, 0.1f, -2f, -0.7f, -2.63f)
                lineTo(5.13f, 24f)
                lineToRelative(3.5f, -2.71f)
                curveToRelative(0.79f, -0.62f, 1.07f, -1.7f, 0.7f, -2.63f)
                lineToRelative(-1.67f, -4.1f)
                lineToRelative(4.38f, -0.6f)
                curveToRelative(1f, -0.14f, 1.78f, -0.92f, 1.92f, -1.92f)
                lineToRelative(0.6f, -4.38f)
                lineToRelative(4.1f, 1.66f)
                curveToRelative(0.93f, 0.38f, 2f, 0.1f, 2.63f, -0.7f)
                close()
            }
        }.build()
        return _AddStarburst48!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst48: ImageVector? = null
