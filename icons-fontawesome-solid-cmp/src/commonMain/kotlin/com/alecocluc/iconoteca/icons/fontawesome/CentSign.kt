package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CentSign: ImageVector
    get() {
        if (_CentSign != null) {
            return _CentSign!!
        }
        _CentSign = ImageVector.Builder(
            name = "CentSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 25.4f)
                curveToRelative(43.6f, 5.2f, 83f, 24.5f, 113.3f, 53.1f)
                curveToRelative(12.9f, 12.1f, 13.4f, 32.4f, 1.3f, 45.2f)
                reflectiveCurveToRelative(-32.4f, 13.4f, -45.2f, 1.3f)
                curveToRelative(-24.4f, -23f, -57.2f, -37.1f, -93.3f, -37.1f)
                curveToRelative(-75.1f, 0f, -136f, 60.9f, -136f, 136f)
                reflectiveCurveToRelative(60.9f, 136f, 136f, 136f)
                curveToRelative(36.2f, 0f, 69f, -14.1f, 93.3f, -37.1f)
                curveToRelative(12.9f, -12.1f, 33.1f, -11.5f, 45.2f, 1.3f)
                reflectiveCurveToRelative(11.5f, 33.1f, -1.3f, 45.2f)
                curveTo(323f, 430.1f, 283.6f, 449.4f, 240f, 454.6f)
                lineToRelative(0f, 25.4f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -28f)
                curveTo(84.7f, 433.5f, 16f, 352.8f, 16f, 256f)
                reflectiveCurveTo(84.7f, 78.5f, 176f, 60f)
                lineToRelative(0f, -28f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _CentSign!!
    }

@Suppress("ObjectPropertyName")
private var _CentSign: ImageVector? = null
