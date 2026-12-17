package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ICursor: ImageVector
    get() {
        if (_ICursor != null) {
            return _ICursor!!
        }
        _ICursor = ImageVector.Builder(
            name = "ICursor",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.1f, 29.3f)
                curveTo(-1.4f, 47f, 11.7f, 62.4f, 29.3f, 63.9f)
                lineToRelative(8f, 0.7f)
                curveTo(70.5f, 67.3f, 96f, 95f, 96f, 128.3f)
                lineToRelative(0f, 95.7f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 95.7f)
                curveToRelative(0f, 33.3f, -25.5f, 61f, -58.7f, 63.8f)
                lineToRelative(-8f, 0.7f)
                curveTo(11.7f, 449.6f, -1.4f, 465f, 0.1f, 482.7f)
                reflectiveCurveTo(17f, 513.4f, 34.7f, 511.9f)
                lineToRelative(8f, -0.7f)
                curveToRelative(34.1f, -2.8f, 64.2f, -18.9f, 85.4f, -42.9f)
                curveToRelative(21.2f, 24f, 51.2f, 40f, 85.4f, 42.9f)
                lineToRelative(8f, 0.7f)
                curveToRelative(17.6f, 1.5f, 33.1f, -11.6f, 34.5f, -29.2f)
                reflectiveCurveToRelative(-11.6f, -33.1f, -29.2f, -34.5f)
                lineToRelative(-8f, -0.7f)
                curveTo(185.5f, 444.7f, 160f, 417f, 160f, 383.7f)
                lineToRelative(0f, -95.7f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -95.7f)
                curveToRelative(0f, -33.3f, 25.5f, -61f, 58.7f, -63.8f)
                lineToRelative(8f, -0.7f)
                curveToRelative(17.6f, -1.5f, 30.7f, -16.9f, 29.2f, -34.5f)
                reflectiveCurveTo(239f, -1.4f, 221.3f, 0.1f)
                lineToRelative(-8f, 0.7f)
                curveToRelative(-34.1f, 2.8f, -64.2f, 18.9f, -85.4f, 42.9f)
                curveToRelative(-21.2f, -24f, -51.2f, -40f, -85.4f, -42.9f)
                lineToRelative(-8f, -0.7f)
                curveTo(17f, -1.4f, 1.6f, 11.7f, 0.1f, 29.3f)
                close()
            }
        }.build()
        return _ICursor!!
    }

@Suppress("ObjectPropertyName")
private var _ICursor: ImageVector? = null
