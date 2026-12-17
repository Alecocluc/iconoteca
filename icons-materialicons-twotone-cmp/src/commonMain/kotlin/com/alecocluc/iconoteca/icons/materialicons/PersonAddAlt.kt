package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonAddAlt: ImageVector
    get() {
        if (_PersonAddAlt != null) {
            return _PersonAddAlt!!
        }
        _PersonAddAlt = ImageVector.Builder(
            name = "PersonAddAlt",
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
                moveTo(14.48f, 16.34f)
                curveTo(13.29f, 15.73f, 11.37f, 15f, 9f, 15f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, -0.2f, -0.72f, -0.52f, -0.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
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
                moveToRelative(11f, 3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                close()
                moveToRelative(-4.61f, 5.56f)
                curveTo(13.71f, 13.7f, 11.53f, 13f, 9f, 13f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 1f, 17.22f)
                verticalLineTo(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(15f, 18f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f)
                curveTo(4.71f, 15.73f, 6.63f, 15f, 9f, 15f)
                curveToRelative(2.37f, 0f, 4.29f, 0.73f, 5.48f, 1.34f)
                curveToRelative(0.32f, 0.16f, 0.52f, 0.5f, 0.52f, 0.88f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _PersonAddAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAddAlt: ImageVector? = null
