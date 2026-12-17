package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandsPraying: ImageVector
    get() {
        if (_HandsPraying != null) {
            return _HandsPraying!!
        }
        _HandsPraying = ImageVector.Builder(
            name = "HandsPraying",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 296f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -112.6f)
                lineToRelative(88.2f, -119.7f)
                curveToRelative(13.1f, -17.8f, 9.3f, -42.8f, -8.5f, -55.9f)
                reflectiveCurveToRelative(-42.8f, -9.3f, -55.9f, 8.5f)
                lineTo(106.5f, 142.9f)
                curveTo(89.3f, 166.2f, 80f, 194.5f, 80f, 223.6f)
                lineToRelative(0f, 110.7f)
                lineToRelative(-58.1f, 19.4f)
                curveTo(8.8f, 358f, 0f, 370.2f, 0f, 384f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 10f, 4.7f, 19.5f, 12.7f, 25.5f)
                reflectiveCurveToRelative(18.4f, 8f, 28.1f, 5.2f)
                lineToRelative(154.4f, -44.1f)
                curveToRelative(55f, -15.7f, 92.8f, -65.9f, 92.8f, -123.1f)
                lineTo(288f, 224f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 72f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(0f, -72f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 119.6f)
                curveToRelative(0f, 57.2f, 37.9f, 107.4f, 92.8f, 123.1f)
                lineToRelative(154.4f, 44.1f)
                curveToRelative(9.7f, 2.8f, 20f, 0.8f, 28.1f, -5.2f)
                reflectiveCurveTo(640f, 490f, 640f, 480f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -13.8f, -8.8f, -26f, -21.9f, -30.4f)
                lineToRelative(-58.1f, -19.4f)
                lineToRelative(0f, -110.7f)
                curveToRelative(0f, -29f, -9.3f, -57.3f, -26.5f, -80.7f)
                lineTo(440.2f, 16.3f)
                curveTo(427.1f, -1.5f, 402.1f, -5.3f, 384.3f, 7.8f)
                reflectiveCurveToRelative(-21.6f, 38.1f, -8.5f, 55.9f)
                lineTo(464f, 183.4f)
                lineTo(464f, 296f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                close()
            }
        }.build()
        return _HandsPraying!!
    }

@Suppress("ObjectPropertyName")
private var _HandsPraying: ImageVector? = null
