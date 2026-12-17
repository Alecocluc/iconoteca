package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Icons8: ImageVector
    get() {
        if (_Icons8 != null) {
            return _Icons8!!
        }
        _Icons8 = ImageVector.Builder(
            name = "Icons8",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(12f)
                close()
                moveTo(18f, 12f)
                curveToRelative(3.3137f, 0f, 6f, -2.6863f, 6f, -6f)
                reflectiveCurveToRelative(-2.6863f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.6863f, -6f, 6f)
                reflectiveCurveToRelative(2.6863f, 6f, 6f, 6f)
                close()
                moveTo(18f, 24f)
                curveToRelative(3.3137f, 0f, 6f, -2.6863f, 6f, -6f)
                reflectiveCurveToRelative(-2.6863f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.6863f, -6f, 6f)
                reflectiveCurveToRelative(2.6863f, 6f, 6f, 6f)
                close()
            }
        }.build()
        return _Icons8!!
    }

@Suppress("ObjectPropertyName")
private var _Icons8: ImageVector? = null
