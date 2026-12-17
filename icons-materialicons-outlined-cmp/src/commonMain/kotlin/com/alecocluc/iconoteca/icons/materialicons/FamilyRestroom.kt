package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FamilyRestroom: ImageVector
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
                lineToRelative(-2.54f, -7.63f)
                arcTo(2.01f, 2.01f, 0f, false, false, 18.06f, 7f)
                horizontalLineToRelative(-0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, 1.37f)
                lineToRelative(-0.86f, 2.58f)
                curveToRelative(1.08f, 0.6f, 1.82f, 1.73f, 1.82f, 3.05f)
                verticalLineToRelative(8f)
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
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(6.5f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.82f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.82f, 0f, -1.5f, 0.68f, -1.5f, 1.5f)
                verticalLineToRelative(4f)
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
