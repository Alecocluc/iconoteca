package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Mediation: ImageVector
    get() {
        if (_Mediation != null) {
            return _Mediation!!
        }
        _Mediation = ImageVector.Builder(
            name = "Mediation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 12f)
                lineToRelative(-4f, 4f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(18.17f, 13f)
                horizontalLineToRelative(-5.23f)
                arcTo(8.974f, 8.974f, 0f, false, true, 8f, 20.05f)
                arcTo(3.005f, 3.005f, 0f, false, true, 5f, 23f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                curveToRelative(0.95f, 0f, 1.78f, 0.45f, 2.33f, 1.14f)
                arcTo(6.969f, 6.969f, 0f, false, false, 10.91f, 13f)
                horizontalLineToRelative(-3.1f)
                curveTo(7.4f, 14.16f, 6.3f, 15f, 5f, 15f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                curveToRelative(1.3f, 0f, 2.4f, 0.84f, 2.82f, 2f)
                horizontalLineToRelative(3.1f)
                curveToRelative(-0.32f, -2.23f, -1.69f, -4.1f, -3.59f, -5.14f)
                curveTo(6.78f, 6.55f, 5.95f, 7f, 5f, 7f)
                curveTo(3.34f, 7f, 2f, 5.66f, 2f, 4f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 2.99f, 2.95f)
                arcTo(8.974f, 8.974f, 0f, false, true, 12.93f, 11f)
                horizontalLineToRelative(5.23f)
                lineToRelative(-1.58f, -1.59f)
                lineTo(18f, 8f)
                lineToRelative(4f, 4f)
                close()
            }
        }.build()
        return _Mediation!!
    }

@Suppress("ObjectPropertyName")
private var _Mediation: ImageVector? = null
