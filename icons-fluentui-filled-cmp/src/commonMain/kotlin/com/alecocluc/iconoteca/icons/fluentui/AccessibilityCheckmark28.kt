package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AccessibilityCheckmark28: ImageVector
    get() {
        if (_AccessibilityCheckmark28 != null) {
            return _AccessibilityCheckmark28!!
        }
        _AccessibilityCheckmark28 = ImageVector.Builder(
            name = "AccessibilityCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7.5f)
                arcTo(2.75f, 2.75f, 0f, true, false, 14f, 2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 5.5f)
                close()
                moveTo(6.24f, 5.12f)
                arcToRelative(2.48f, 2.48f, 0f, true, false, -1.53f, 4.71f)
                lineToRelative(4.6f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.69f, 0.95f)
                verticalLineToRelative(3.1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 0.37f)
                lineTo(7.18f, 22.6f)
                curveToRelative(-0.51f, 1.27f, 0.1f, 2.7f, 1.36f, 3.22f)
                curveToRelative(1.26f, 0.51f, 2.7f, -0.1f, 3.21f, -1.36f)
                lineToRelative(0.63f, -1.58f)
                arcTo(7.5f, 7.5f, 0f, false, true, 18f, 13.15f)
                verticalLineToRelative(-0.87f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.95f)
                lineToRelative(4.59f, -1.5f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, -1.53f, -4.7f)
                lineToRelative(-3.11f, 1f)
                curveToRelative(-0.46f, 0.15f, -0.8f, 0.47f, -1.01f, 0.82f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -7.28f, 0f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -1f, -0.82f)
                lineToRelative(-3.12f, -1f)
                close()
                moveTo(26f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(18f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _AccessibilityCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityCheckmark28: ImageVector? = null
