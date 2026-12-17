package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Star: ImageVector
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
                moveTo(309.5f, -18.9f)
                curveToRelative(-4.1f, -8f, -12.4f, -13.1f, -21.4f, -13.1f)
                reflectiveCurveToRelative(-17.3f, 5.1f, -21.4f, 13.1f)
                lineTo(193.1f, 125.3f)
                lineTo(33.2f, 150.7f)
                curveToRelative(-8.9f, 1.4f, -16.3f, 7.7f, -19.1f, 16.3f)
                reflectiveCurveToRelative(-0.5f, 18f, 5.8f, 24.4f)
                lineToRelative(114.4f, 114.5f)
                lineToRelative(-25.2f, 159.9f)
                curveToRelative(-1.4f, 8.9f, 2.3f, 17.9f, 9.6f, 23.2f)
                reflectiveCurveToRelative(16.9f, 6.1f, 25f, 2f)
                lineTo(288.1f, 417.6f)
                lineTo(432.4f, 491f)
                curveToRelative(8f, 4.1f, 17.7f, 3.3f, 25f, -2f)
                reflectiveCurveToRelative(11f, -14.2f, 9.6f, -23.2f)
                lineTo(441.7f, 305.9f)
                lineTo(556.1f, 191.4f)
                curveToRelative(6.4f, -6.4f, 8.6f, -15.8f, 5.8f, -24.4f)
                reflectiveCurveToRelative(-10.1f, -14.9f, -19.1f, -16.3f)
                lineTo(383f, 125.3f)
                lineTo(309.5f, -18.9f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
