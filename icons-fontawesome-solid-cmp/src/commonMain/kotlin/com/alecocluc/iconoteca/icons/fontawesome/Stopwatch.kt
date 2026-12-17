package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Stopwatch: ImageVector
    get() {
        if (_Stopwatch != null) {
            return _Stopwatch!!
        }
        _Stopwatch = ImageVector.Builder(
            name = "Stopwatch",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.5f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 25.3f)
                curveToRelative(-108f, 11.9f, -192f, 103.5f, -192f, 214.7f)
                curveToRelative(0f, 119.3f, 96.7f, 216f, 216f, 216f)
                reflectiveCurveToRelative(216f, -96.7f, 216f, -216f)
                curveToRelative(0f, -39.8f, -10.8f, -77.1f, -29.6f, -109.2f)
                lineToRelative(28.2f, -28.2f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-23.4f, 23.4f)
                curveToRelative(-32.9f, -30.2f, -75.2f, -50.3f, -122f, -55.5f)
                lineToRelative(0f, -25.3f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-112f, 0f)
                close()
                moveToRelative(80f, 184f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _Stopwatch!!
    }

@Suppress("ObjectPropertyName")
private var _Stopwatch: ImageVector? = null
