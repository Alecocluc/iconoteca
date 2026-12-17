package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.OilCan: ImageVector
    get() {
        if (_OilCan != null) {
            return _OilCan!!
        }
        _OilCan = ImageVector.Builder(
            name = "OilCan",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 128f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(192f, 64f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-176f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64.8f)
                curveToRelative(0f, 19f, 11.2f, 36.2f, 28.5f, 43.9f)
                lineToRelative(67.5f, 30f)
                lineToRelative(0f, 21.3f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(259.1f, 0f)
                curveToRelative(18.4f, 0f, 35.8f, -7.9f, 48f, -21.7f)
                lineTo(633.5f, 187.7f)
                curveToRelative(12.3f, -13.9f, -0.3f, -35.4f, -18.4f, -31.5f)
                lineTo(448f, 192f)
                lineTo(397.5f, 166.8f)
                curveToRelative(-8.9f, -4.4f, -18.7f, -6.8f, -28.6f, -6.8f)
                lineToRelative(-80.9f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                close()
                moveTo(96f, 208f)
                lineToRelative(0f, 86.1f)
                lineToRelative(-48f, -21.3f)
                lineToRelative(0f, -64.8f)
                lineToRelative(48f, 0f)
                close()
            }
        }.build()
        return _OilCan!!
    }

@Suppress("ObjectPropertyName")
private var _OilCan: ImageVector? = null
