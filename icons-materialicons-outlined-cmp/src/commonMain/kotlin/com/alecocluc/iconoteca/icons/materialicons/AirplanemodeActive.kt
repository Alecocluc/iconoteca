package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AirplanemodeActive: ImageVector
    get() {
        if (_AirplanemodeActive != null) {
            return _AirplanemodeActive!!
        }
        _AirplanemodeActive = ImageVector.Builder(
            name = "AirplanemodeActive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 16f)
                verticalLineToRelative(-2f)
                lineToRelative(-8.5f, -5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(9f)
                lineTo(2f, 14f)
                verticalLineToRelative(2f)
                lineToRelative(8.5f, -2.5f)
                verticalLineTo(19f)
                lineTo(8f, 20.5f)
                verticalLineTo(22f)
                lineToRelative(4f, -1f)
                lineToRelative(4f, 1f)
                verticalLineToRelative(-1.5f)
                lineTo(13.5f, 19f)
                verticalLineToRelative(-5.5f)
                lineTo(22f, 16f)
                close()
            }
        }.build()
        return _AirplanemodeActive!!
    }

@Suppress("ObjectPropertyName")
private var _AirplanemodeActive: ImageVector? = null
