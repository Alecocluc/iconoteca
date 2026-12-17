package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Flatware: ImageVector
    get() {
        if (_Flatware != null) {
            return _Flatware!!
        }
        _Flatware = ImageVector.Builder(
            name = "Flatware",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7.08f)
                curveToRelative(0f, 1.77f, -0.84f, 3.25f, -2f, 3.82f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-9.1f)
                curveToRelative(-1.16f, -0.57f, -2f, -2.05f, -2f, -3.82f)
                curveTo(10.01f, 4.83f, 11.35f, 3f, 13f, 3f)
                curveToRelative(1.66f, 0f, 3f, 1.83f, 3f, 4.08f)
                close()
                moveToRelative(2.27f, -3.9f)
                curveToRelative(-0.63f, -0.19f, -1.27f, 0.31f, -1.27f, 0.97f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.46f, -0.86f, -3.26f, -2.73f, -3.82f)
                close()
                moveTo(8.28f, 3f)
                curveToRelative(-0.4f, 0f, -0.72f, 0.32f, -0.72f, 0.72f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.84f)
                verticalLineTo(3.72f)
                curveTo(6.72f, 3.32f, 6.4f, 3f, 6f, 3f)
                reflectiveCurveToRelative(-0.72f, 0.32f, -0.72f, 0.72f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.84f)
                verticalLineTo(3.72f)
                curveToRelative(0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f)
                reflectiveCurveTo(3f, 3.32f, 3f, 3.72f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-9f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3.72f)
                curveToRelative(0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f)
                close()
            }
        }.build()
        return _Flatware!!
    }

@Suppress("ObjectPropertyName")
private var _Flatware: ImageVector? = null
