package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ConciergeBell: ImageVector
    get() {
        if (_ConciergeBell != null) {
            return _ConciergeBell!!
        }
        _ConciergeBell = ImageVector.Builder(
            name = "ConciergeBell",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 64f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 33.3f)
                curveTo(124.8f, 156.7f, 40.2f, 243.7f, 32.6f, 352f)
                lineToRelative(446.9f, 0f)
                curveTo(471.8f, 243.7f, 387.2f, 156.7f, 280f, 145.3f)
                lineToRelative(0f, -33.3f)
                lineToRelative(16f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(24f, 400f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(464f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(24f, 400f)
                close()
            }
        }.build()
        return _ConciergeBell!!
    }

@Suppress("ObjectPropertyName")
private var _ConciergeBell: ImageVector? = null
