package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PeopleAlt: ImageVector
    get() {
        if (_PeopleAlt != null) {
            return _PeopleAlt!!
        }
        _PeopleAlt = ImageVector.Builder(
            name = "PeopleAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 15f)
                curveToRelative(-2.7f, 0f, -5.8f, 1.29f, -6f, 2.01f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1f)
                curveToRelative(-0.2f, -0.71f, -3.3f, -2f, -6f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.67f, 13.13f)
                curveTo(18.04f, 14.06f, 19f, 15.32f, 19f, 17f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.18f, -3.57f, -3.47f, -6.33f, -3.87f)
                close()
                moveTo(15f, 12f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                curveToRelative(-0.47f, 0f, -0.91f, 0.1f, -1.33f, 0.24f)
                arcToRelative(5.98f, 5.98f, 0f, false, true, 0f, 7.52f)
                curveToRelative(0.42f, 0.14f, 0.86f, 0.24f, 1.33f, 0.24f)
                close()
                moveToRelative(-6f, 0f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(0f, 7f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
                moveToRelative(6f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.99f)
                curveTo(3.2f, 16.29f, 6.3f, 15f, 9f, 15f)
                reflectiveCurveToRelative(5.8f, 1.29f, 6f, 2f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _PeopleAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleAlt: ImageVector? = null
