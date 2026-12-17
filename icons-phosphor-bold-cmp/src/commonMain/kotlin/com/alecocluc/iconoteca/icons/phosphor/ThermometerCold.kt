package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ThermometerCold: ImageVector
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
                moveTo(246.14f, 81.52f)
                lineToRelative(-14.72f, 4.79f)
                lineToRelative(9.1f, 12.52f)
                arcToRelative(12f, 12f, 0f, true, true, -19.42f, 14.11f)
                lineTo(212f, 100.42f)
                lineToRelative(-9.1f, 12.52f)
                arcToRelative(12f, 12f, 0f, true, true, -19.42f, -14.11f)
                lineToRelative(9.1f, -12.52f)
                lineToRelative(-14.72f, -4.79f)
                arcToRelative(12f, 12f, 0f, true, true, 7.41f, -22.82f)
                lineTo(200f, 63.48f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(63.48f)
                lineToRelative(14.73f, -4.78f)
                arcToRelative(12f, 12f, 0f, true, true, 7.41f, 22.82f)
                close()
                moveTo(160f, 150.69f)
                arcToRelative(64f, 64f, 0f, true, true, -104f, 0f)
                verticalLineTo(56f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                close()
                moveTo(148f, 188f)
                arcToRelative(40f, 40f, 0f, false, false, -9.23f, -25.55f)
                arcToRelative(12f, 12f, 0f, false, true, -2.77f, -7.68f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(98.78f)
                arcToRelative(12f, 12f, 0f, false, true, -2.91f, 7.83f)
                arcTo(40f, 40f, 0f, true, false, 148f, 188f)
                close()
                moveToRelative(-28f, -20.78f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(47.22f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 0f)
                close()
            }
        }.build()
        return _ThermometerCold!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerCold: ImageVector? = null
