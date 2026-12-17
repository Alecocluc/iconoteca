package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddHome: ImageVector
    get() {
        if (_AddHome != null) {
            return _AddHome!!
        }
        _AddHome = ImageVector.Builder(
            name = "AddHome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 5.5f)
                lineTo(6f, 10f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5.08f)
                curveToRelative(-0.62f, -4.3f, 2.72f, -8f, 6.92f, -8f)
                verticalLineToRelative(-1f)
                lineToRelative(-6f, -4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 19f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(1f)
                curveToRelative(0.7f, 0f, 1.37f, 0.1f, 2f, 0.29f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                lineToRelative(-8f, 6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(7.68f)
                curveToRelative(-0.3f, -0.62f, -0.5f, -1.29f, -0.6f, -2f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(3f, 5.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _AddHome!!
    }

@Suppress("ObjectPropertyName")
private var _AddHome: ImageVector? = null
