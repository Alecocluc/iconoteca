package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.IceCream: ImageVector
    get() {
        if (_IceCream != null) {
            return _IceCream!!
        }
        _IceCream = ImageVector.Builder(
            name = "IceCream",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335.1f, 160f)
                curveToRelative(0.6f, -5.3f, 0.9f, -10.6f, 0.9f, -16f)
                curveToRelative(0f, -79.5f, -64.5f, -144f, -144f, -144f)
                reflectiveCurveTo(48f, 64.5f, 48f, 144f)
                curveToRelative(0f, 5.4f, 0.3f, 10.7f, 0.9f, 16f)
                lineToRelative(-0.9f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                reflectiveCurveToRelative(21.5f, 48f, 48f, 48f)
                lineToRelative(288f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineToRelative(-0.9f, 0f)
                close()
                moveTo(64f, 304f)
                lineTo(169.2f, 529.5f)
                curveToRelative(4.1f, 8.8f, 13f, 14.5f, 22.8f, 14.5f)
                reflectiveCurveToRelative(18.6f, -5.7f, 22.8f, -14.5f)
                lineTo(320f, 304f)
                lineTo(64f, 304f)
                close()
            }
        }.build()
        return _IceCream!!
    }

@Suppress("ObjectPropertyName")
private var _IceCream: ImageVector? = null
