package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AccessibilityCheckmark32: ImageVector
    get() {
        if (_AccessibilityCheckmark32 != null) {
            return _AccessibilityCheckmark32!!
        }
        _AccessibilityCheckmark32 = ImageVector.Builder(
            name = "AccessibilityCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.32f, 5.75f)
                lineToRelative(-4.6f, -1.58f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, 5.8f)
                lineTo(11f, 14.03f)
                verticalLineToRelative(3.76f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, 0.44f)
                lineToRelative(-3.6f, 7.36f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, 5.53f, 2.7f)
                lineToRelative(1.46f, -3f)
                arcToRelative(9.02f, 9.02f, 0f, false, true, 0f, -4.53f)
                lineToRelative(-0.09f, 0.15f)
                lineToRelative(-3.17f, 6.5f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, -1.92f, -0.94f)
                lineToRelative(3.59f, -7.37f)
                arcToRelative(3f, 3f, 0f, false, false, 0.3f, -1.31f)
                verticalLineToRelative(-4.12f)
                curveToRelative(0f, -0.64f, -0.4f, -1.2f, -1.01f, -1.42f)
                lineTo(5.72f, 10.1f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, 0.7f, -2.03f)
                lineToRelative(7.63f, 2.62f)
                arcToRelative(6f, 6f, 0f, false, false, 3.9f, 0f)
                lineToRelative(7.63f, -2.62f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, 0.7f, 2.03f)
                lineTo(20f, 12.24f)
                curveToRelative(-0.6f, 0.21f, -1.01f, 0.78f, -1.01f, 1.42f)
                verticalLineToRelative(1.28f)
                curveToRelative(0.63f, -0.32f, 1.3f, -0.56f, 2f, -0.72f)
                verticalLineToRelative(-0.2f)
                lineToRelative(5.93f, -2.04f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, -5.81f)
                lineToRelative(-4.6f, 1.58f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(7f, 13.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _AccessibilityCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityCheckmark32: ImageVector? = null
