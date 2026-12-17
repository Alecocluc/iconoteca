package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AccessibilityCheckmark48: ImageVector
    get() {
        if (_AccessibilityCheckmark48 != null) {
            return _AccessibilityCheckmark48!!
        }
        _AccessibilityCheckmark48 = ImageVector.Builder(
            name = "AccessibilityCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 14.5f)
                arcTo(5.25f, 5.25f, 0f, true, false, 24f, 4f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 0f, 10.5f)
                close()
                moveToRelative(-12.29f, -4.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -2.9f, 7.98f)
                lineToRelative(7.86f, 2.87f)
                curveToRelative(0.2f, 0.07f, 0.33f, 0.26f, 0.33f, 0.47f)
                verticalLineToRelative(4.44f)
                curveToRelative(0f, 0.35f, -0.06f, 0.7f, -0.2f, 1.03f)
                lineToRelative(-4.49f, 11.11f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 7.88f, 3.18f)
                lineToRelative(1.23f, -3.04f)
                arcTo(13.02f, 13.02f, 0f, false, true, 31f, 22.35f)
                verticalLineToRelative(-0.77f)
                curveToRelative(0f, -0.21f, 0.14f, -0.4f, 0.33f, -0.47f)
                lineToRelative(7.88f, -2.87f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, -2.91f, -7.98f)
                lineToRelative(-3.81f, 1.38f)
                curveToRelative(-0.82f, 0.3f, -1.43f, 0.9f, -1.8f, 1.55f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -13.36f, 0f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, -1.8f, -1.55f)
                lineToRelative(-3.82f, -1.38f)
                close()
                moveTo(45f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-4.3f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(32f, 37.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _AccessibilityCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityCheckmark48: ImageVector? = null
