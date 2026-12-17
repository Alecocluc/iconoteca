package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareYoutube: ImageVector
    get() {
        if (_SquareYoutube != null) {
            return _SquareYoutube!!
        }
        _SquareYoutube = ImageVector.Builder(
            name = "SquareYoutube",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 256.2f)
                lineToRelative(-95.2f, -54.1f)
                lineToRelative(0f, 108.2f)
                lineToRelative(95.2f, -54.1f)
                close()
                moveTo(384f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
                moveToRelative(14.4f, 136.1f)
                curveToRelative(7.6f, 28.6f, 7.6f, 88.2f, 7.6f, 88.2f)
                reflectiveCurveToRelative(0f, 59.6f, -7.6f, 88.1f)
                curveToRelative(-4.2f, 15.8f, -16.5f, 27.7f, -32.2f, 31.9f)
                curveToRelative(-28.3f, 7.7f, -142.2f, 7.7f, -142.2f, 7.7f)
                reflectiveCurveToRelative(-113.9f, 0f, -142.2f, -7.6f)
                curveToRelative(-15.7f, -4.2f, -28f, -16.1f, -32.2f, -31.9f)
                curveToRelative(-7.6f, -28.6f, -7.6f, -88.2f, -7.6f, -88.2f)
                reflectiveCurveToRelative(0f, -59.7f, 7.6f, -88.2f)
                curveToRelative(4.2f, -15.8f, 16.5f, -28.2f, 32.2f, -32.4f)
                curveToRelative(28.3f, -7.7f, 142.2f, -7.7f, 142.2f, -7.7f)
                reflectiveCurveToRelative(113.9f, 0f, 142.2f, 7.7f)
                curveToRelative(15.7f, 4.2f, 28f, 16.6f, 32.2f, 32.4f)
                close()
            }
        }.build()
        return _SquareYoutube!!
    }

@Suppress("ObjectPropertyName")
private var _SquareYoutube: ImageVector? = null
