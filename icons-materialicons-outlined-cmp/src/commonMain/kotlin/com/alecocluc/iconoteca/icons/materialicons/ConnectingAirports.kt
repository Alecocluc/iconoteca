package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ConnectingAirports: ImageVector
    get() {
        if (_ConnectingAirports != null) {
            return _ConnectingAirports!!
        }
        _ConnectingAirports = ImageVector.Builder(
            name = "ConnectingAirports",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.4f, 17f)
                lineToRelative(1.3f, 4.4f)
                horizontalLineToRelative(-1.1f)
                lineTo(13f, 17f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                lineToRelative(2.6f, -4.4f)
                horizontalLineToRelative(1.1f)
                lineTo(15.4f, 15f)
                horizontalLineToRelative(2.85f)
                lineToRelative(0.75f, -1f)
                horizontalLineToRelative(1f)
                lineToRelative(-0.6f, 2f)
                lineToRelative(0.6f, 2f)
                horizontalLineToRelative(-1f)
                lineToRelative(-0.75f, -1f)
                horizontalLineTo(15.4f)
                close()
                moveTo(5.75f, 7f)
                lineTo(5f, 6f)
                horizontalLineTo(4f)
                lineToRelative(0.6f, 2f)
                lineToRelative(-0.6f, 2f)
                horizontalLineToRelative(1f)
                lineToRelative(0.75f, -1f)
                horizontalLineTo(8.6f)
                lineToRelative(-1.3f, 4.4f)
                horizontalLineToRelative(1.1f)
                lineTo(11f, 9f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                lineTo(8.4f, 2.6f)
                horizontalLineTo(7.3f)
                lineTo(8.6f, 7f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _ConnectingAirports!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectingAirports: ImageVector? = null
