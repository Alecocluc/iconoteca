package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FamilyRestroom: ImageVector
    get() {
        if (_FamilyRestroom != null) {
            return _FamilyRestroom!!
        }
        _FamilyRestroom = ImageVector.Builder(
            name = "FamilyRestroom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.89f, 2f, 2f)
                reflectiveCurveToRelative(-0.89f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.89f, -2f, -2f)
                close()
                moveToRelative(4f, 18f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2.5f)
                lineToRelative(-3f, -9f)
                horizontalLineToRelative(-3f)
                lineToRelative(-1.17f, 3.5f)
                horizontalLineTo(17f)
                verticalLineTo(22f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-7.5f, -10.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveTo(11f, 9.17f, 11f, 10f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveTo(5.5f, 6f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                reflectiveCurveToRelative(-0.89f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.89f, -2f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                close()
                moveToRelative(2f, 16f)
                verticalLineToRelative(-7f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineTo(2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(6.5f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _FamilyRestroom!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyRestroom: ImageVector? = null
