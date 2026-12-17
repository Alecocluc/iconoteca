package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Buzzfeed: ImageVector
    get() {
        if (_Buzzfeed != null) {
            return _Buzzfeed!!
        }
        _Buzzfeed = ImageVector.Builder(
            name = "Buzzfeed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                curveToRelative(0f, 6.627f, -5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.373f, 12f, 12f)
                close()
                moveToRelative(-4.148f, -0.273f)
                lineToRelative(-0.977f, -6.94f)
                lineToRelative(-6.5f, 2.624f)
                lineToRelative(2.575f, 1.487f)
                lineToRelative(-2.435f, 4.215f)
                lineTo(8.3f, 10.68f)
                lineToRelative(-4.153f, 7.19f)
                lineToRelative(2.327f, 1.346f)
                lineToRelative(2.812f, -4.868f)
                lineTo(13.5f, 16.78f)
                lineToRelative(3.777f, -6.54f)
                lineToRelative(2.575f, 1.487f)
                close()
            }
        }.build()
        return _Buzzfeed!!
    }

@Suppress("ObjectPropertyName")
private var _Buzzfeed: ImageVector? = null
