package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AddHome: ImageVector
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
            ) {
                moveTo(18f, 11f)
                curveToRelative(0.7f, 0f, 1.37f, 0.1f, 2f, 0.29f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                lineToRelative(-8f, 6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(7.68f)
                arcTo(6.995f, 6.995f, 0f, false, true, 18f, 11f)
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
