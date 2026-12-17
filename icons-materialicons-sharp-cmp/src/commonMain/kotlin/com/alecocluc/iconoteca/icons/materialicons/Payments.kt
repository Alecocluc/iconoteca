package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Payments: ImageVector
    get() {
        if (_Payments != null) {
            return _Payments!!
        }
        _Payments = ImageVector.Builder(
            name = "Payments",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 7f)
                verticalLineToRelative(13f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(17f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-4f, 9f)
                horizontalLineTo(1f)
                verticalLineTo(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-6f, -6f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                close()
            }
        }.build()
        return _Payments!!
    }

@Suppress("ObjectPropertyName")
private var _Payments: ImageVector? = null
