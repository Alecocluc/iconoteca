package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ThermometerCold: ImageVector
    get() {
        if (_ThermometerCold != null) {
            return _ThermometerCold!!
        }
        _ThermometerCold = ImageVector.Builder(
            name = "ThermometerCold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.91f, 77.72f)
                lineToRelative(-20f, 6.49f)
                lineToRelative(12.34f, 17f)
                arcToRelative(8f, 8f, 0f, true, true, -12.94f, 9.4f)
                lineTo(216f, 93.61f)
                lineToRelative(-12.34f, 17f)
                arcToRelative(8f, 8f, 0f, false, true, -12.94f, -9.4f)
                lineToRelative(12.34f, -17f)
                lineToRelative(-20f, -6.49f)
                arcTo(8f, 8f, 0f, false, true, 188f, 62.5f)
                lineTo(208f, 69f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(69f)
                lineToRelative(20f, -6.49f)
                arcToRelative(8f, 8f, 0f, false, true, 4.95f, 15.22f)
                close()
                moveTo(176f, 192f)
                arcToRelative(56f, 56f, 0f, true, true, -88f, -45.92f)
                verticalLineTo(40f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineTo(146.08f)
                arcTo(56f, 56f, 0f, false, true, 176f, 192f)
                close()
                moveTo(136f, 40f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _ThermometerCold!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerCold: ImageVector? = null
