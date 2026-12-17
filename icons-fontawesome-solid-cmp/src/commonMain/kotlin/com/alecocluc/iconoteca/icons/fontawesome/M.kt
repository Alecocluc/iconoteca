package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.M: ImageVector
    get() {
        if (_M != null) {
            return _M!!
        }
        _M = ImageVector.Builder(
            name = "M",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.7f, 33.4f)
                curveToRelative(13.5f, -4.1f, 28.1f, 1.1f, 35.9f, 12.9f)
                lineTo(224f, 294.3f)
                lineTo(389.4f, 46.3f)
                curveToRelative(7.8f, -11.7f, 22.4f, -17f, 35.9f, -12.9f)
                reflectiveCurveTo(448f, 49.9f, 448f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -278.3f)
                lineToRelative(-133.4f, 200.1f)
                curveToRelative(-5.9f, 8.9f, -15.9f, 14.2f, -26.6f, 14.2f)
                reflectiveCurveToRelative(-20.7f, -5.3f, -26.6f, -14.2f)
                lineTo(64f, 169.7f)
                lineTo(64f, 448f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineTo(0f, 64f)
                curveTo(0f, 49.9f, 9.2f, 37.5f, 22.7f, 33.4f)
                close()
            }
        }.build()
        return _M!!
    }

@Suppress("ObjectPropertyName")
private var _M: ImageVector? = null
