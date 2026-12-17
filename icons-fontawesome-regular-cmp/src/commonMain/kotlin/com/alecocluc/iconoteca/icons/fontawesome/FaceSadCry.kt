package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceSadCry: ImageVector
    get() {
        if (_FaceSadCry != null) {
            return _FaceSadCry!!
        }
        _FaceSadCry = ImageVector.Builder(
            name = "FaceSadCry",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 406.1f)
                lineTo(400f, 288f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 152.6f)
                curveToRelative(-28.7f, 15f, -61.4f, 23.4f, -96f, 23.4f)
                reflectiveCurveToRelative(-67.3f, -8.5f, -96f, -23.4f)
                lineTo(160f, 288f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 118.1f)
                curveTo(72.6f, 368.2f, 48f, 315f, 48f, 256f)
                curveTo(48f, 141.1f, 141.1f, 48f, 256f, 48f)
                reflectiveCurveToRelative(208f, 93.1f, 208f, 208f)
                curveToRelative(0f, 59f, -24.6f, 112.2f, -64f, 150.1f)
                close()
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(152f, 196f)
                lineToRelative(16f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                curveToRelative(0f, -33.1f, -26.9f, -60f, -60f, -60f)
                lineToRelative(-16f, 0f)
                curveToRelative(-33.1f, 0f, -60f, 26.9f, -60f, 60f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(9f, -20f, 20f, -20f)
                close()
                moveToRelative(172f, 20f)
                curveToRelative(0f, -11f, 9f, -20f, 20f, -20f)
                lineToRelative(16f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                curveToRelative(0f, -33.1f, -26.9f, -60f, -60f, -60f)
                lineToRelative(-16f, 0f)
                curveToRelative(-33.1f, 0f, -60f, 26.9f, -60f, 60f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                close()
                moveTo(208f, 336f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                reflectiveCurveToRelative(48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                reflectiveCurveToRelative(-48f, 21.5f, -48f, 48f)
                close()
            }
        }.build()
        return _FaceSadCry!!
    }

@Suppress("ObjectPropertyName")
private var _FaceSadCry: ImageVector? = null
