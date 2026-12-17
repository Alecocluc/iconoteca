package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirlineSeatLegroomReduced: ImageVector
    get() {
        if (_AirlineSeatLegroomReduced != null) {
            return _AirlineSeatLegroomReduced!!
        }
        _AirlineSeatLegroomReduced = ImageVector.Builder(
            name = "AirlineSeatLegroomReduced",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.97f, 19.2f)
                curveToRelative(0.18f, 0.96f, -0.55f, 1.8f, -1.47f, 1.8f)
                horizontalLineToRelative(-2.69f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, -2.49f)
                lineTo(15f, 14f)
                horizontalLineTo(9f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                lineToRelative(-2f, 7f)
                horizontalLineToRelative(1.44f)
                curveToRelative(0.73f, 0f, 1.39f, 0.49f, 1.53f, 1.2f)
                close()
                moveTo(5f, 12f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(8f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomReduced!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomReduced: ImageVector? = null
