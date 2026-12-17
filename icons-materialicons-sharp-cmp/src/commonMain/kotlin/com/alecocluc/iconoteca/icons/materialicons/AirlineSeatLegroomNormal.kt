package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AirlineSeatLegroomNormal: ImageVector
    get() {
        if (_AirlineSeatLegroomNormal != null) {
            return _AirlineSeatLegroomNormal!!
        }
        _AirlineSeatLegroomNormal = ImageVector.Builder(
            name = "AirlineSeatLegroomNormal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 15f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(17f, 3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomNormal!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomNormal: ImageVector? = null
