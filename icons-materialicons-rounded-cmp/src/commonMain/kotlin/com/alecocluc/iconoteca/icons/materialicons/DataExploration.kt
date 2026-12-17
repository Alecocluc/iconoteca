package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DataExploration: ImageVector
    get() {
        if (_DataExploration != null) {
            return _DataExploration!!
        }
        _DataExploration = ImageVector.Builder(
            name = "DataExploration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                reflectiveCurveTo(2f, 6.48f, 2f, 12f)
                curveToRelative(0f, 1.33f, 0.26f, 2.61f, 0.74f, 3.77f)
                lineToRelative(4.61f, -4.62f)
                arcToRelative(1f, 1f, 0f, false, true, 1.35f, -0.06f)
                lineToRelative(2.6f, 2.19f)
                lineTo(14.58f, 10f)
                horizontalLineTo(14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-0.58f)
                lineToRelative(-3.94f, 3.93f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -1.35f, 0.05f)
                lineToRelative(-2.59f, -2.19f)
                lineToRelative(-4.4f, 4.4f)
                arcTo(9.996f, 9.996f, 0f, false, false, 12f, 22f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-2.5f, 8.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _DataExploration!!
    }

@Suppress("ObjectPropertyName")
private var _DataExploration: ImageVector? = null
