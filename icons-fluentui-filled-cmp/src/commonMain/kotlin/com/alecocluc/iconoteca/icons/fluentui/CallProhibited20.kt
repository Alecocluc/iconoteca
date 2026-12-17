package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallProhibited20: ImageVector
    get() {
        if (_CallProhibited20 != null) {
            return _CallProhibited20!!
        }
        _CallProhibited20 = ImageVector.Builder(
            name = "CallProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.96f, 6.94f)
                lineToRelative(-0.16f, 0.83f)
                curveToRelative(-0.15f, 0.78f, -0.87f, 1.3f, -1.7f, 1.22f)
                lineToRelative(-1.63f, -0.16f)
                curveToRelative(-0.72f, -0.07f, -1.25f, -0.59f, -1.47f, -1.33f)
                curveToRelative(-0.3f, -1f, -0.5f, -1.75f, -0.5f, -1.75f)
                arcToRelative(6.63f, 6.63f, 0f, false, false, -5f, 0f)
                reflectiveCurveTo(7.3f, 6.5f, 7f, 7.5f)
                curveToRelative(-0.2f, 0.67f, -0.5f, 1.26f, -1.2f, 1.33f)
                lineToRelative(-1.63f, 0.16f)
                curveToRelative(-0.81f, 0.08f, -1.6f, -0.43f, -1.82f, -1.2f)
                lineToRelative(-0.25f, -0.84f)
                curveToRelative(-0.25f, -0.82f, -0.03f, -1.7f, 0.58f, -2.28f)
                curveTo(4.1f, 3.3f, 6.67f, 2.51f, 9.99f, 2.5f)
                curveToRelative(3.33f, 0f, 5.6f, 0.78f, 7.16f, 2.16f)
                curveToRelative(0.66f, 0.58f, 0.97f, 1.46f, 0.8f, 2.28f)
                close()
                moveTo(6.82f, 16.68f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 6.36f, -6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, 6.36f)
                close()
                moveToRelative(5.65f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.57f, 0.32f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.33f, 4.57f)
                close()
                moveToRelative(-0.37f, -5.28f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.9f, -4.9f)
                close()
            }
        }.build()
        return _CallProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _CallProhibited20: ImageVector? = null
