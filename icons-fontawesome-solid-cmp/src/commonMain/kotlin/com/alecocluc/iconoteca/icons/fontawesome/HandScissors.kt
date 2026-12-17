package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandScissors: ImageVector
    get() {
        if (_HandScissors != null) {
            return _HandScissors!!
        }
        _HandScissors = ImageVector.Builder(
            name = "HandScissors",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 208f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                lineToRelative(180.2f, 0f)
                curveToRelative(-7.6f, 8.5f, -12.2f, 19.7f, -12.2f, 32f)
                curveToRelative(0f, 25.3f, 19.5f, 46f, 44.3f, 47.9f)
                curveToRelative(-7.7f, 8.5f, -12.3f, 19.8f, -12.3f, 32.1f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(96f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                lineToRelative(0f, -113.1f)
                curveToRelative(0f, -40.2f, -16f, -78.8f, -44.4f, -107.3f)
                curveToRelative(-22.8f, -22.8f, -53.6f, -35.6f, -85.8f, -35.6f)
                lineTo(336f, 64f)
                curveToRelative(-21.3f, 0f, -39.3f, 13.9f, -45.6f, 33.1f)
                lineToRelative(74.5f, 23.7f)
                curveToRelative(8.4f, 2.7f, 13.1f, 11.7f, 10.4f, 20.1f)
                reflectiveCurveToRelative(-11.7f, 13.1f, -20.1f, 10.4f)
                lineToRelative(-67.1f, -21.4f)
                lineToRelative(0f, 0.1f)
                lineToRelative(-204f, -64.1f)
                curveTo(62.9f, 59.2f, 40.5f, 70.9f, 33.9f, 92f)
                reflectiveCurveToRelative(5.1f, 43.5f, 26.2f, 50.2f)
                lineTo(269.5f, 208f)
                lineTo(40f, 208f)
                close()
            }
        }.build()
        return _HandScissors!!
    }

@Suppress("ObjectPropertyName")
private var _HandScissors: ImageVector? = null
