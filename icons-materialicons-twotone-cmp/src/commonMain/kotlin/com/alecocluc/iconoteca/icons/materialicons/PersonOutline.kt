package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonOutline: ImageVector
    get() {
        if (_PersonOutline != null) {
            return _PersonOutline!!
        }
        _PersonOutline = ImageVector.Builder(
            name = "PersonOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.9f, 8f)
                arcToRelative(2.1f, 2.1f, 0f, true, false, 4.2f, 0f)
                arcToRelative(2.1f, 2.1f, 0f, true, false, -4.2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 14.9f)
                curveToRelative(-2.97f, 0f, -6.1f, 1.46f, -6.1f, 2.1f)
                verticalLineToRelative(1.1f)
                horizontalLineToRelative(12.2f)
                verticalLineTo(17f)
                curveToRelative(0f, -0.64f, -3.13f, -2.1f, -6.1f, -2.1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
                moveToRelative(6.1f, 5.1f)
                horizontalLineTo(5.9f)
                verticalLineTo(17f)
                curveToRelative(0f, -0.64f, 3.13f, -2.1f, 6.1f, -2.1f)
                reflectiveCurveToRelative(6.1f, 1.46f, 6.1f, 2.1f)
                verticalLineToRelative(1.1f)
                close()
                moveTo(12f, 12f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6.1f)
                arcToRelative(2.1f, 2.1f, 0f, true, true, 0f, 4.2f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 0f, -4.2f)
                close()
            }
        }.build()
        return _PersonOutline!!
    }

@Suppress("ObjectPropertyName")
private var _PersonOutline: ImageVector? = null
