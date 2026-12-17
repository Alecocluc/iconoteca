package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AccessibilityMore16: ImageVector
    get() {
        if (_AccessibilityMore16 != null) {
            return _AccessibilityMore16!!
        }
        _AccessibilityMore16 = ImageVector.Builder(
            name = "AccessibilityMore16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.06f, 9.36f)
                lineToRelative(1.66f, 3.13f)
                lineToRelative(-0.22f, 0.2f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -3f, 0f)
                curveToRelative(-0.14f, -0.16f, -0.3f, -0.28f, -0.49f, -0.4f)
                lineToRelative(-0.79f, -1.48f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.44f, 0f)
                lineToRelative(-0.79f, 1.47f)
                arcTo(2f, 2f, 0f, false, false, 6f, 14f)
                lineToRelative(0.01f, 0.13f)
                lineToRelative(-0.01f, 0.03f)
                arcToRelative(1.6f, 1.6f, 0f, true, true, -2.81f, -1.5f)
                lineToRelative(1.75f, -3.3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 9.13f)
                verticalLineTo(7.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, -0.47f)
                lineToRelative(-1.7f, -0.68f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, -0.87f, -2.07f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.08f, -0.87f)
                lineToRelative(0.78f, 0.31f)
                curveToRelative(0.26f, 0.1f, 0.44f, 0.3f, 0.55f, 0.52f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 4.95f, 0f)
                curveToRelative(0.1f, -0.22f, 0.29f, -0.41f, 0.54f, -0.52f)
                lineToRelative(0.78f, -0.31f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.08f, 0.87f)
                curveToRelative(0.33f, 0.81f, -0.05f, 1.74f, -0.87f, 2.07f)
                lineToRelative(-1.7f, 0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, 0.47f)
                verticalLineToRelative(1.92f)
                curveToRelative(0f, 0.08f, 0.01f, 0.16f, 0.05f, 0.23f)
                close()
                moveTo(8f, 4.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 8f, 1f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveToRelative(6f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _AccessibilityMore16!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityMore16: ImageVector? = null
