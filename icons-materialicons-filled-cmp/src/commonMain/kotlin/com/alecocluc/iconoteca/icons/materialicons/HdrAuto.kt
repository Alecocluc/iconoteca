package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.HdrAuto: ImageVector
    get() {
        if (_HdrAuto != null) {
            return _HdrAuto!!
        }
        _HdrAuto = ImageVector.Builder(
            name = "HdrAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.04f, 8.04f)
                horizontalLineToRelative(-0.09f)
                lineToRelative(-1.6f, 4.55f)
                horizontalLineToRelative(3.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(3.21f, 15f)
                lineToRelative(-0.98f, -2.81f)
                horizontalLineTo(9.78f)
                lineToRelative(-1f, 2.81f)
                horizontalLineToRelative(-1.9f)
                lineToRelative(4.13f, -11f)
                horizontalLineToRelative(1.97f)
                lineToRelative(4.13f, 11f)
                horizontalLineToRelative(-1.9f)
                close()
            }
        }.build()
        return _HdrAuto!!
    }

@Suppress("ObjectPropertyName")
private var _HdrAuto: ImageVector? = null
