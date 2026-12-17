package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Star: ImageVector
    get() {
        if (_Star != null) {
            return _Star!!
        }
        _Star = ImageVector.Builder(
            name = "Star",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288.1f, -32f)
                curveToRelative(9f, 0f, 17.3f, 5.1f, 21.4f, 13.1f)
                lineTo(383f, 125.3f)
                lineTo(542.9f, 150.7f)
                curveToRelative(8.9f, 1.4f, 16.3f, 7.7f, 19.1f, 16.3f)
                reflectiveCurveToRelative(0.5f, 18f, -5.8f, 24.4f)
                lineTo(441.7f, 305.9f)
                lineTo(467f, 465.8f)
                curveToRelative(1.4f, 8.9f, -2.3f, 17.9f, -9.6f, 23.2f)
                reflectiveCurveToRelative(-17f, 6.1f, -25f, 2f)
                lineTo(288.1f, 417.6f)
                lineTo(143.8f, 491f)
                curveToRelative(-8f, 4.1f, -17.7f, 3.3f, -25f, -2f)
                reflectiveCurveToRelative(-11f, -14.2f, -9.6f, -23.2f)
                lineTo(134.4f, 305.9f)
                lineTo(20f, 191.4f)
                curveToRelative(-6.4f, -6.4f, -8.6f, -15.8f, -5.8f, -24.4f)
                reflectiveCurveToRelative(10.1f, -14.9f, 19.1f, -16.3f)
                lineToRelative(159.9f, -25.4f)
                lineToRelative(73.6f, -144.2f)
                curveToRelative(4.1f, -8f, 12.4f, -13.1f, 21.4f, -13.1f)
                close()
                moveToRelative(0f, 76.8f)
                lineTo(230.3f, 158f)
                curveToRelative(-3.5f, 6.8f, -10f, 11.6f, -17.6f, 12.8f)
                lineToRelative(-125.5f, 20f)
                lineToRelative(89.8f, 89.9f)
                curveToRelative(5.4f, 5.4f, 7.9f, 13.1f, 6.7f, 20.7f)
                lineToRelative(-19.8f, 125.5f)
                lineToRelative(113.3f, -57.6f)
                curveToRelative(6.8f, -3.5f, 14.9f, -3.5f, 21.8f, 0f)
                lineToRelative(113.3f, 57.6f)
                lineToRelative(-19.8f, -125.5f)
                curveToRelative(-1.2f, -7.6f, 1.3f, -15.3f, 6.7f, -20.7f)
                lineToRelative(89.8f, -89.9f)
                lineToRelative(-125.5f, -20f)
                curveToRelative(-7.6f, -1.2f, -14.1f, -6f, -17.6f, -12.8f)
                lineTo(288.1f, 44.8f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
