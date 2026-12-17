package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Facebook: ImageVector
    get() {
        if (_Facebook != null) {
            return _Facebook!!
        }
        _Facebook = ImageVector.Builder(
            name = "Facebook",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 256f)
                curveTo(512f, 114.6f, 397.4f, 0f, 256f, 0f)
                reflectiveCurveTo(0f, 114.6f, 0f, 256f)
                curveTo(0f, 376f, 82.7f, 476.8f, 194.2f, 504.5f)
                lineToRelative(0f, -170.3f)
                lineToRelative(-52.8f, 0f)
                lineToRelative(0f, -78.2f)
                lineToRelative(52.8f, 0f)
                lineToRelative(0f, -33.7f)
                curveToRelative(0f, -87.1f, 39.4f, -127.5f, 125f, -127.5f)
                curveToRelative(16.2f, 0f, 44.2f, 3.2f, 55.7f, 6.4f)
                lineToRelative(0f, 70.8f)
                curveToRelative(-6f, -0.6f, -16.5f, -1f, -29.6f, -1f)
                curveToRelative(-42f, 0f, -58.2f, 15.9f, -58.2f, 57.2f)
                lineToRelative(0f, 27.8f)
                lineToRelative(83.6f, 0f)
                lineToRelative(-14.4f, 78.2f)
                lineToRelative(-69.3f, 0f)
                lineToRelative(0f, 175.9f)
                curveTo(413.8f, 494.8f, 512f, 386.9f, 512f, 256f)
                close()
            }
        }.build()
        return _Facebook!!
    }

@Suppress("ObjectPropertyName")
private var _Facebook: ImageVector? = null
