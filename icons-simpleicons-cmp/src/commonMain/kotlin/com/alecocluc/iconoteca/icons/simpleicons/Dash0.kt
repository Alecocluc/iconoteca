package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dash0: ImageVector
    get() {
        if (_Dash0 != null) {
            return _Dash0!!
        }
        _Dash0 = ImageVector.Builder(
            name = "Dash0",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 4.421f)
                curveToRelative(4.883f, 0f, 8.842f, 3.393f, 8.842f, 7.579f)
                reflectiveCurveTo(4.883f, 19.579f, 0f, 19.579f)
                close()
                moveToRelative(16.421f, 0f)
                curveTo(20.608f, 4.421f, 24f, 7.814f, 24f, 12f)
                reflectiveCurveToRelative(-3.392f, 7.579f, -7.579f, 7.579f)
                reflectiveCurveTo(8.842f, 16.186f, 8.842f, 12f)
                reflectiveCurveToRelative(3.393f, -7.579f, 7.579f, -7.579f)
            }
        }.build()
        return _Dash0!!
    }

@Suppress("ObjectPropertyName")
private var _Dash0: ImageVector? = null
