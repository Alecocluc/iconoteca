package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AddTask: ImageVector
    get() {
        if (_AddTask != null) {
            return _AddTask!!
        }
        _AddTask = ImageVector.Builder(
            name = "AddTask",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.29f, 5.89f)
                lineToRelative(-10f, 10f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(9.29f, -9.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.71f, 0f, -8.48f, -4.09f, -7.95f, -8.9f)
                curveToRelative(0.39f, -3.52f, 3.12f, -6.41f, 6.61f, -6.99f)
                curveToRelative(1.81f, -0.3f, 3.53f, 0.02f, 4.99f, 0.78f)
                arcToRelative(1.003f, 1.003f, 0f, false, false, 0.93f, -1.78f)
                curveToRelative(-1.47f, -0.75f, -3.13f, -1.16f, -4.9f, -1.11f)
                curveToRelative(-5.14f, 0.16f, -9.41f, 4.34f, -9.67f, 9.47f)
                curveTo(1.72f, 17.24f, 6.3f, 22f, 12f, 22f)
                curveToRelative(1.2f, 0f, 2.34f, -0.21f, 3.41f, -0.6f)
                curveToRelative(0.68f, -0.25f, 0.87f, -1.13f, 0.35f, -1.65f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -1.04f, -0.23f)
                curveToRelative(-0.85f, 0.31f, -1.77f, 0.48f, -2.72f, 0.48f)
                close()
                moveToRelative(7f, -5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _AddTask!!
    }

@Suppress("ObjectPropertyName")
private var _AddTask: ImageVector? = null
