package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PieChartOutline: ImageVector
    get() {
        if (_PieChartOutline != null) {
            return _PieChartOutline!!
        }
        _PieChartOutline = ImageVector.Builder(
            name = "PieChartOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveToRelative(1f, 2.07f)
                curveToRelative(3.61f, 0.45f, 6.48f, 3.33f, 6.93f, 6.93f)
                horizontalLineTo(14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(4.07f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -4.06f, 3.07f, -7.44f, 7f, -7.93f)
                verticalLineToRelative(15.87f)
                curveToRelative(-3.93f, -0.5f, -7f, -3.88f, -7f, -7.94f)
                close()
                moveToRelative(9f, 7.93f)
                verticalLineTo(14f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(5.93f)
                arcTo(8.002f, 8.002f, 0f, false, true, 13f, 19.93f)
                close()
            }
        }.build()
        return _PieChartOutline!!
    }

@Suppress("ObjectPropertyName")
private var _PieChartOutline: ImageVector? = null
