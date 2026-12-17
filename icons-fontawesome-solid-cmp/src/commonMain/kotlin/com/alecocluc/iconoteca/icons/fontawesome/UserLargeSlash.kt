package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserLargeSlash: ImageVector
    get() {
        if (_UserLargeSlash != null) {
            return _UserLargeSlash!!
        }
        _UserLargeSlash = ImageVector.Builder(
            name = "UserLargeSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(311.5f, 245.7f)
                curveToRelative(55f, -10.9f, 96.5f, -59.5f, 96.5f, -117.7f)
                curveToRelative(0f, -66.3f, -53.7f, -120f, -120f, -120f)
                curveToRelative(-58.2f, 0f, -106.8f, 41.5f, -117.7f, 96.5f)
                lineTo(41f, -24.9f)
                close()
                moveTo(235.6f, 305.4f)
                curveTo(147.9f, 316.6f, 80f, 391.5f, 80f, 482.3f)
                curveTo(80f, 498.7f, 93.3f, 512f, 109.7f, 512f)
                lineToRelative(332.5f, 0f)
                lineToRelative(-206.6f, -206.6f)
                close()
            }
        }.build()
        return _UserLargeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _UserLargeSlash: ImageVector? = null
