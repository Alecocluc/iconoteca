package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RemoveFormat: ImageVector
    get() {
        if (_RemoveFormat != null) {
            return _RemoveFormat!!
        }
        _RemoveFormat = ImageVector.Builder(
            name = "RemoveFormat",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(322.7f, 256.9f)
                lineTo(368.2f, 96f)
                lineTo(471f, 96f)
                lineTo(465f, 120.2f)
                curveToRelative(-4.3f, 17.1f, 6.1f, 34.5f, 23.3f, 38.8f)
                reflectiveCurveToRelative(34.5f, -6.1f, 38.8f, -23.3f)
                lineToRelative(11f, -44.1f)
                curveTo(545.6f, 61.3f, 522.7f, 32f, 491.5f, 32f)
                lineToRelative(-319f, 0f)
                curveToRelative(-19.8f, 0f, -37.3f, 12.1f, -44.5f, 30.1f)
                lineToRelative(-87f, -87f)
                close()
                moveTo(180.4f, 114.5f)
                lineToRelative(4.6f, -18.5f)
                lineToRelative(116.7f, 0f)
                lineToRelative(-30.8f, 109f)
                lineToRelative(-90.5f, -90.5f)
                close()
                moveTo(241f, 310.8f)
                lineTo(211.3f, 416f)
                lineTo(160f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-42.2f, 0f)
                lineToRelative(15.1f, -53.3f)
                lineToRelative(-51.9f, -51.9f)
                close()
            }
        }.build()
        return _RemoveFormat!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveFormat: ImageVector? = null
