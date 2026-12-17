package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Outlet: ImageVector
    get() {
        if (_Outlet != null) {
            return _Outlet!!
        }
        _Outlet = ImageVector.Builder(
            name = "Outlet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveTo(8f, 12f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.89f)
                curveToRelative(0f, -1f, 0.68f, -1.92f, 1.66f, -2.08f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(2f, -6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Outlet!!
    }

@Suppress("ObjectPropertyName")
private var _Outlet: ImageVector? = null
