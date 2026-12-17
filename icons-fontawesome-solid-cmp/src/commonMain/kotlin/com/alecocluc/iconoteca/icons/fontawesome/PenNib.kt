package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PenNib: ImageVector
    get() {
        if (_PenNib != null) {
            return _PenNib!!
        }
        _PenNib = ImageVector.Builder(
            name = "PenNib",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368.5f, 18.3f)
                lineToRelative(-50.1f, 50.1f)
                lineToRelative(125.3f, 125.3f)
                lineToRelative(50.1f, -50.1f)
                curveToRelative(21.9f, -21.9f, 21.9f, -57.3f, 0f, -79.2f)
                lineTo(447.7f, 18.3f)
                curveToRelative(-21.9f, -21.9f, -57.3f, -21.9f, -79.2f, 0f)
                close()
                moveTo(279.3f, 97.2f)
                lineToRelative(-0.5f, 0.1f)
                lineToRelative(-144.1f, 43.2f)
                curveToRelative(-19.9f, 6f, -35.7f, 21.2f, -42.3f, 41f)
                lineTo(3.8f, 445.8f)
                curveToRelative(-2.9f, 8.7f, -1.9f, 18.2f, 2.5f, 26f)
                lineTo(161.7f, 316.4f)
                curveToRelative(-1.1f, -4f, -1.6f, -8.1f, -1.6f, -12.4f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                curveToRelative(-4.3f, 0f, -8.5f, -0.6f, -12.4f, -1.6f)
                lineTo(40.3f, 505.7f)
                curveToRelative(7.8f, 4.4f, 17.2f, 5.4f, 26f, 2.5f)
                lineToRelative(264.3f, -88.6f)
                curveToRelative(19.7f, -6.6f, 35f, -22.4f, 41f, -42.3f)
                lineToRelative(43.2f, -144.1f)
                lineToRelative(0.1f, -0.5f)
                lineToRelative(-135.5f, -135.5f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
