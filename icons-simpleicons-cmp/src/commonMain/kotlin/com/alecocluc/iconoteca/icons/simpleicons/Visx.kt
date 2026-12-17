package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Visx: ImageVector
    get() {
        if (_Visx != null) {
            return _Visx!!
        }
        _Visx = ImageVector.Builder(
            name = "Visx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.00195f, 0f)
                lineTo(12f, 11.51953f)
                lineTo(23.99805f, 0f)
                horizontalLineToRelative(-5.8711f)
                lineTo(12f, 6.08984f)
                lineTo(5.87305f, 0f)
                close()
                moveToRelative(23.9961f, 0f)
                lineTo(12.47852f, 11.99805f)
                lineToRelative(11.51953f, 11.99804f)
                verticalLineTo(18.125f)
                lineToRelative(-6.08985f, -6.12695f)
                lineToRelative(6.08985f, -6.12696f)
                close()
                moveTo(0.00195f, 0.0039f)
                verticalLineTo(5.875f)
                lineToRelative(6.08985f, 6.12695f)
                lineToRelative(-6.08985f, 6.12696f)
                verticalLineTo(24f)
                lineToRelative(11.5039f, -11.99805f)
                close()
                moveToRelative(0f, 23.9961f)
                horizontalLineToRelative(5.8711f)
                lineTo(12f, 17.91016f)
                lineTo(18.12695f, 24f)
                horizontalLineToRelative(5.8711f)
                lineTo(12f, 12.4707f)
                close()
            }
        }.build()
        return _Visx!!
    }

@Suppress("ObjectPropertyName")
private var _Visx: ImageVector? = null
