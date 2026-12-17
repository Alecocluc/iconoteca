package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LegendToggle: ImageVector
    get() {
        if (_LegendToggle != null) {
            return _LegendToggle!!
        }
        _LegendToggle = ImageVector.Builder(
            name = "LegendToggle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 15f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(14f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(14f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-4f, -6f)
                lineToRelative(4.58f, -3.25f)
                curveToRelative(0.26f, -0.19f, 0.42f, -0.49f, 0.42f, -0.81f)
                curveToRelative(0f, -0.81f, -0.92f, -1.29f, -1.58f, -0.82f)
                lineTo(15f, 8.55f)
                lineTo(10f, 5f)
                lineTo(4.48f, 8.36f)
                curveToRelative(-0.3f, 0.19f, -0.48f, 0.51f, -0.48f, 0.86f)
                curveToRelative(0f, 0.78f, 0.85f, 1.26f, 1.52f, 0.85f)
                lineToRelative(4.4f, -2.68f)
                lineTo(15f, 11f)
                close()
            }
        }.build()
        return _LegendToggle!!
    }

@Suppress("ObjectPropertyName")
private var _LegendToggle: ImageVector? = null
