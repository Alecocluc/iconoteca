package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallProhibited48: ImageVector
    get() {
        if (_CallProhibited48 != null) {
            return _CallProhibited48!!
        }
        _CallProhibited48 = ImageVector.Builder(
            name = "CallProhibited48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42.3f, 20.17f)
                curveToRelative(2.58f, -3.7f, 1.92f, -9.04f, -2.59f, -10.99f)
                arcTo(39.66f, 39.66f, 0f, false, false, 24f, 6f)
                curveTo(17.4f, 6f, 12.05f, 7.56f, 8.29f, 9.18f)
                curveToRelative(-4.5f, 1.95f, -5.17f, 7.3f, -2.6f, 11f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 4f, 1.79f)
                lineToRelative(3.16f, -0.37f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 4.38f, -3.6f)
                lineToRelative(0.71f, -2.2f)
                curveToRelative(0.23f, -0.71f, 0.66f, -1.11f, 1.1f, -1.2f)
                curveToRelative(1.28f, -0.3f, 3.1f, -0.45f, 4.96f, -0.45f)
                curveToRelative(1.86f, 0f, 3.67f, 0.15f, 4.96f, 0.44f)
                curveToRelative(0.44f, 0.1f, 0.87f, 0.5f, 1.1f, 1.2f)
                lineToRelative(0.71f, 2.21f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 4.38f, 3.6f)
                lineToRelative(3.17f, 0.37f)
                curveToRelative(1.56f, 0.18f, 3.09f, -0.5f, 3.98f, -1.8f)
                close()
                moveTo(24f, 44f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, 22f)
                close()
                moveToRelative(0f, -2.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 6.83f, -13.56f)
                lineToRelative(-11.9f, 11.89f)
                arcTo(8.46f, 8.46f, 0f, false, false, 24f, 41.5f)
                close()
                moveToRelative(-6.83f, -3.44f)
                lineToRelative(11.9f, -11.89f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -11.9f, 11.9f)
                close()
            }
        }.build()
        return _CallProhibited48!!
    }

@Suppress("ObjectPropertyName")
private var _CallProhibited48: ImageVector? = null
