package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AccessibilityMore24: ImageVector
    get() {
        if (_AccessibilityMore24 != null) {
            return _AccessibilityMore24!!
        }
        _AccessibilityMore24 = ImageVector.Builder(
            name = "AccessibilityMore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.88f, 19.02f)
                curveToRelative(0.12f, 0.36f, 0.14f, 0.73f, 0.08f, 1.09f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.24f, 1.42f)
                lineToRelative(-1.02f, -2.96f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.48f, 0f)
                lineToRelative(-0.56f, 1.65f)
                arcTo(2.46f, 2.46f, 0f, false, false, 8f, 20.5f)
                curveToRelative(0f, 0.55f, 0.19f, 1.06f, 0.5f, 1.48f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -2.38f, -2.96f)
                lineTo(8f, 13.56f)
                verticalLineToRelative(-3.04f)
                arcToRelative(1f, 1f, 0f, false, false, -0.6f, -0.92f)
                lineTo(4.36f, 8.32f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -1.18f, -2.96f)
                arcToRelative(2.27f, 2.27f, 0f, false, true, 2.96f, -1.18f)
                lineToRelative(1.6f, 0.68f)
                curveToRelative(0.35f, 0.14f, 0.58f, 0.42f, 0.7f, 0.73f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, 7.1f, 0f)
                curveToRelative(0.12f, -0.3f, 0.35f, -0.58f, 0.7f, -0.73f)
                lineToRelative(1.6f, -0.68f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, 2.96f, 1.18f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -1.18f, 2.96f)
                lineTo(16.61f, 9.6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.6f, 0.92f)
                verticalLineToRelative(3.04f)
                lineToRelative(1.87f, 5.46f)
                close()
                moveTo(12f, 6.5f)
                arcTo(2.25f, 2.25f, 0f, true, false, 12f, 2f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveTo(10.5f, 19f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _AccessibilityMore24!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityMore24: ImageVector? = null
