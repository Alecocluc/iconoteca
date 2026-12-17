package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AccessibilityCheckmark32: ImageVector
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
                moveTo(16f, 9f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(7.07f, 6.17f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, -2f, 5.8f)
                lineToRelative(5.6f, 1.93f)
                curveToRelative(0.2f, 0.07f, 0.33f, 0.26f, 0.33f, 0.48f)
                verticalLineToRelative(3.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.22f)
                lineTo(7.3f, 25.58f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, 5.52f, 2.7f)
                lineToRelative(1.46f, -3f)
                arcToRelative(9.02f, 9.02f, 0f, false, true, 6.74f, -11.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, -0.32f)
                lineToRelative(5.6f, -1.92f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, -5.81f)
                lineToRelative(-2.98f, 1.02f)
                curveToRelative(-0.52f, 0.18f, -0.9f, 0.55f, -1.14f, 0.97f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -9.62f, 0f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -1.14f, -0.97f)
                lineTo(7.07f, 6.17f)
                close()
                moveTo(23f, 15.5f)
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
