package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareWebAwesome: ImageVector
    get() {
        if (_SquareWebAwesome != null) {
            return _SquareWebAwesome!!
        }
        _SquareWebAwesome = ImageVector.Builder(
            name = "SquareWebAwesome",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(235f, 177.6f)
                lineToRelative(53f, 46.4f)
                lineToRelative(52.2f, -10.4f)
                curveToRelative(-2.6f, -3.9f, -4.2f, -8.5f, -4.2f, -13.6f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                curveToRelative(0f, 13f, -10.3f, 23.6f, -23.2f, 24f)
                lineTo(304.5f, 349.1f)
                curveToRelative(-5.2f, 11.5f, -16.6f, 18.9f, -29.2f, 18.9f)
                lineToRelative(-102.6f, 0f)
                curveToRelative(-12.6f, 0f, -24f, -7.4f, -29.2f, -18.9f)
                lineTo(87.2f, 224f)
                curveToRelative(-12.9f, -0.4f, -23.2f, -11f, -23.2f, -24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                curveToRelative(0f, 5f, -1.5f, 9.7f, -4.2f, 13.6f)
                lineTo(160f, 224f)
                lineTo(213.1f, 177.6f)
                curveToRelative(-8.9f, -4.1f, -15f, -13.1f, -15f, -23.6f)
                curveToRelative(0f, -14.4f, 11.6f, -26f, 26f, -26f)
                reflectiveCurveToRelative(26f, 11.6f, 26f, 26f)
                curveToRelative(0f, 10.5f, -6.2f, 19.5f, -15.1f, 23.6f)
                close()
            }
        }.build()
        return _SquareWebAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _SquareWebAwesome: ImageVector? = null
