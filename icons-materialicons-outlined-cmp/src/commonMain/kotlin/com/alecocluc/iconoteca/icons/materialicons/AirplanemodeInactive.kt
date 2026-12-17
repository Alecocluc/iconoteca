package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AirplanemodeInactive: ImageVector
    get() {
        if (_AirplanemodeInactive != null) {
            return _AirplanemodeInactive!!
        }
        _AirplanemodeInactive = ImageVector.Builder(
            name = "AirplanemodeInactive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 7.67f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                lineToRelative(8.5f, 5f)
                verticalLineToRelative(2f)
                lineToRelative(-4.49f, -1.32f)
                lineToRelative(-7.01f, -7.01f)
                close()
                moveToRelative(9.28f, 14.94f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-7.69f, -7.7f)
                lineToRelative(-3.94f, -3.94f)
                lineToRelative(-6.75f, -6.75f)
                lineToRelative(-1.42f, 1.41f)
                lineToRelative(6.38f, 6.38f)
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
                verticalLineToRelative(-2.67f)
                lineToRelative(6.28f, 6.28f)
                close()
            }
        }.build()
        return _AirplanemodeInactive!!
    }

@Suppress("ObjectPropertyName")
private var _AirplanemodeInactive: ImageVector? = null
