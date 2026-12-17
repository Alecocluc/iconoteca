package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Soap: ImageVector
    get() {
        if (_Soap != null) {
            return _Soap!!
        }
        _Soap = ImageVector.Builder(
            name = "Soap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 6f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                moveToRelative(0f, -1.5f)
                curveTo(13.01f, 4.5f, 12f, 5.51f, 12f, 6.75f)
                reflectiveCurveTo(13.01f, 9f, 14.25f, 9f)
                reflectiveCurveToRelative(2.25f, -1.01f, 2.25f, -2.25f)
                reflectiveCurveToRelative(-1.01f, -2.25f, -2.25f, -2.25f)
                close()
                moveToRelative(5.75f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f)
                moveTo(20f, 4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, -1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveTo(15f, 3.33f, 15f, 2.5f)
                reflectiveCurveTo(15.67f, 1f, 16.5f, 1f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(1f, 12.68f)
                verticalLineTo(23f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(9f)
                verticalLineTo(17f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineTo(10f)
                horizontalLineTo(8.86f)
                lineToRelative(1.88f, -3.3f)
                lineTo(9.12f, 5f)
                lineTo(1f, 12.68f)
                close()
            }
        }.build()
        return _Soap!!
    }

@Suppress("ObjectPropertyName")
private var _Soap: ImageVector? = null
