package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallProhibited24: ImageVector
    get() {
        if (_CallProhibited24 != null) {
            return _CallProhibited24!!
        }
        _CallProhibited24 = ImageVector.Builder(
            name = "CallProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.93f, 5.66f)
                curveToRelative(-1.96f, -1.73f, -5.02f, -2.6f, -9.18f, -2.59f)
                curveToRelative(-4.16f, 0f, -7.13f, 0.88f, -8.9f, 2.6f)
                arcToRelative(2.82f, 2.82f, 0f, false, false, -0.73f, 2.86f)
                lineToRelative(0.31f, 1.03f)
                arcToRelative(2.17f, 2.17f, 0f, false, false, 2.28f, 1.51f)
                lineToRelative(2.03f, -0.2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.71f, -1.55f)
                lineToRelative(0.4f, -2.2f)
                arcToRelative(8.1f, 8.1f, 0f, false, true, 6.22f, -0.18f)
                lineToRelative(0.64f, 2.35f)
                curveToRelative(0.22f, 0.85f, 0.98f, 1.48f, 1.87f, 1.57f)
                lineToRelative(2.05f, 0.2f)
                curveToRelative(1.03f, 0.1f, 1.94f, -0.56f, 2.12f, -1.53f)
                lineToRelative(0.2f, -1.04f)
                curveToRelative(0.2f, -1.02f, -0.2f, -2.1f, -1.02f, -2.83f)
                close()
                moveTo(12f, 22f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
                moveToRelative(-3.3f, -1.75f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -5.56f, 5.56f)
                close()
            }
        }.build()
        return _CallProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _CallProhibited24: ImageVector? = null
