package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PsychologyAlt: ImageVector
    get() {
        if (_PsychologyAlt != null) {
            return _PsychologyAlt!!
        }
        _PsychologyAlt = ImageVector.Builder(
            name = "PsychologyAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.94f, 9.06f)
                curveTo(19.5f, 5.73f, 16.57f, 3f, 13f, 3f)
                curveTo(9.47f, 3f, 6.57f, 5.61f, 6.08f, 9f)
                lineToRelative(-1.93f, 3.48f)
                curveToRelative(-0.41f, 0.66f, 0.07f, 1.52f, 0.85f, 1.52f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.68f)
                arcToRelative(7.016f, 7.016f, 0f, false, false, 3.94f, -7.26f)
                close()
                moveTo(12.5f, 14f)
                curveToRelative(-0.41f, 0f, -0.74f, -0.33f, -0.74f, -0.74f)
                reflectiveCurveToRelative(0.33f, -0.73f, 0.74f, -0.73f)
                reflectiveCurveToRelative(0.73f, 0.32f, 0.73f, 0.73f)
                reflectiveCurveToRelative(-0.31f, 0.74f, -0.73f, 0.74f)
                close()
                moveToRelative(1.76f, -4.32f)
                curveToRelative(-0.44f, 0.65f, -0.86f, 0.85f, -1.09f, 1.27f)
                curveToRelative(-0.09f, 0.17f, -0.13f, 0.28f, -0.13f, 0.82f)
                horizontalLineToRelative(-1.06f)
                curveToRelative(0f, -0.29f, -0.04f, -0.75f, 0.18f, -1.16f)
                curveToRelative(0.28f, -0.51f, 0.83f, -0.81f, 1.14f, -1.26f)
                curveToRelative(0.33f, -0.47f, 0.15f, -1.36f, -0.8f, -1.36f)
                curveToRelative(-0.62f, 0f, -0.92f, 0.47f, -1.05f, 0.86f)
                lineToRelative(-0.96f, -0.4f)
                curveToRelative(0.27f, -0.78f, 0.97f, -1.45f, 2.01f, -1.45f)
                curveToRelative(0.86f, 0f, 1.45f, 0.39f, 1.75f, 0.88f)
                curveToRelative(0.26f, 0.43f, 0.41f, 1.22f, 0.01f, 1.8f)
                close()
            }
        }.build()
        return _PsychologyAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PsychologyAlt: ImageVector? = null
