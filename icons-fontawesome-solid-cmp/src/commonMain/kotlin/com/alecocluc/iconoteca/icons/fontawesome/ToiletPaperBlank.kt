package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToiletPaperBlank: ImageVector
    get() {
        if (_ToiletPaperBlank != null) {
            return _ToiletPaperBlank!!
        }
        _ToiletPaperBlank = ImageVector.Builder(
            name = "ToiletPaperBlank",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(327.1f, 32f)
                curveToRelative(-8.8f, 11.1f, -16f, 23.1f, -21.9f, 34.8f)
                curveToRelative(-21.4f, 42.7f, -33.2f, 98.4f, -33.2f, 157.2f)
                lineToRelative(0f, 264f)
                curveToRelative(0f, 30.9f, -25.1f, 56f, -56f, 56f)
                lineTo(56f, 544f)
                curveToRelative(-30.9f, 0f, -56f, -25.1f, -56f, -56f)
                lineTo(0f, 224f)
                curveTo(0f, 118f, 43f, 32f, 96f, 32f)
                lineToRelative(231.1f, 0f)
                close()
                moveTo(416f, 416f)
                curveToRelative(-53f, 0f, -96f, -86f, -96f, -192f)
                reflectiveCurveToRelative(43f, -192f, 96f, -192f)
                reflectiveCurveToRelative(96f, 86f, 96f, 192f)
                reflectiveCurveToRelative(-43f, 192f, -96f, 192f)
                close()
                moveToRelative(0f, -128f)
                curveToRelative(17.7f, 0f, 32f, -28.7f, 32f, -64f)
                reflectiveCurveToRelative(-14.3f, -64f, -32f, -64f)
                reflectiveCurveToRelative(-32f, 28.7f, -32f, 64f)
                reflectiveCurveToRelative(14.3f, 64f, 32f, 64f)
                close()
            }
        }.build()
        return _ToiletPaperBlank!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaperBlank: ImageVector? = null
