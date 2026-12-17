package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Mediation: ImageVector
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
                moveToRelative(18f, 16f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5.06f)
                arcTo(8.974f, 8.974f, 0f, false, false, 8f, 3.95f)
                arcTo(3.005f, 3.005f, 0f, false, false, 5f, 1f)
                curveTo(3.34f, 1f, 2f, 2.34f, 2f, 4f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                curveToRelative(0.95f, 0f, 1.78f, -0.45f, 2.33f, -1.14f)
                curveTo(9.23f, 6.9f, 10.6f, 8.77f, 10.92f, 11f)
                horizontalLineToRelative(-3.1f)
                curveTo(7.4f, 9.84f, 6.3f, 9f, 5f, 9f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                curveToRelative(1.3f, 0f, 2.4f, -0.84f, 2.82f, -2f)
                horizontalLineToRelative(3.1f)
                curveToRelative(-0.32f, 2.23f, -1.69f, 4.1f, -3.58f, 5.14f)
                curveTo(6.78f, 17.45f, 5.95f, 17f, 5f, 17f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 2.99f, -2.95f)
                arcTo(8.974f, 8.974f, 0f, false, false, 12.93f, 13f)
                horizontalLineTo(18f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Mediation!!
    }

@Suppress("ObjectPropertyName")
private var _Mediation: ImageVector? = null
