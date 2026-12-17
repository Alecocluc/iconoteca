package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Stadium: ImageVector
    get() {
        if (_Stadium != null) {
            return _Stadium!!
        }
        _Stadium = ImageVector.Builder(
            name = "Stadium",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 10.04f)
                curveToRelative(1.38f, 0.49f, 3.77f, 0.96f, 7f, 0.96f)
                reflectiveCurveToRelative(5.62f, -0.47f, 7f, -0.96f)
                curveTo(19f, 9.86f, 16.22f, 9f, 12f, 9f)
                reflectiveCurveToRelative(-7f, 0.86f, -7f, 1.04f)
                close()
                moveToRelative(15f, 1.76f)
                curveToRelative(-1.82f, 0.73f, -4.73f, 1.2f, -8f, 1.2f)
                reflectiveCurveToRelative(-6.18f, -0.47f, -8f, -1.2f)
                verticalLineToRelative(6.78f)
                curveToRelative(0.61f, 0.41f, 2.36f, 1.01f, 5f, 1.28f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3.86f)
                curveToRelative(2.64f, -0.27f, 4.39f, -0.87f, 5f, -1.28f)
                verticalLineTo(11.8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                lineTo(3f, 7f)
                verticalLineTo(3f)
                lineToRelative(4f, 2f)
                close()
                moveToRelative(11f, -2f)
                verticalLineToRelative(4f)
                lineToRelative(4f, -2f)
                lineToRelative(-4f, -2f)
                close()
                moveToRelative(-7f, -1f)
                verticalLineToRelative(4f)
                lineToRelative(4f, -2f)
                lineToRelative(-4f, -2f)
                close()
                moveToRelative(2f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                curveToRelative(-5.05f, -0.15f, -9f, -1.44f, -9f, -3f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.66f, 4.48f, -3f, 10f, -3f)
                reflectiveCurveToRelative(10f, 1.34f, 10f, 3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.56f, -3.95f, 2.85f, -9f, 3f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-8f, -7.96f)
                curveToRelative(1.38f, 0.49f, 3.77f, 0.96f, 7f, 0.96f)
                reflectiveCurveToRelative(5.62f, -0.47f, 7f, -0.96f)
                curveTo(19f, 9.86f, 16.22f, 9f, 12f, 9f)
                reflectiveCurveToRelative(-7f, 0.86f, -7f, 1.04f)
                close()
                moveToRelative(15f, 1.76f)
                curveToRelative(-1.82f, 0.73f, -4.73f, 1.2f, -8f, 1.2f)
                reflectiveCurveToRelative(-6.18f, -0.47f, -8f, -1.2f)
                verticalLineToRelative(6.78f)
                curveToRelative(0.61f, 0.41f, 2.36f, 1.01f, 5f, 1.28f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3.86f)
                curveToRelative(2.64f, -0.27f, 4.39f, -0.87f, 5f, -1.28f)
                verticalLineTo(11.8f)
                close()
            }
        }.build()
        return _Stadium!!
    }

@Suppress("ObjectPropertyName")
private var _Stadium: ImageVector? = null
