package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GlobeOceania: ImageVector
    get() {
        if (_GlobeOceania != null) {
            return _GlobeOceania!!
        }
        _GlobeOceania = ImageVector.Builder(
            name = "GlobeOceania",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(192f, 150.6f)
                curveToRelative(0f, -12.5f, 10.1f, -22.6f, 22.6f, -22.6f)
                lineToRelative(41.4f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-18.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-16f, -16f)
                curveToRelative(-4.2f, -4.2f, -6.6f, -10f, -6.6f, -16f)
                close()
                moveTo(432f, 256f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(411.3f, 379.3f)
                lineToRelative(-32f, 32f)
                curveToRelative(-6.2f, 6.2f, -16.4f, 6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(32f, -32f)
                curveToRelative(6.2f, -6.2f, 16.4f, -6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, 16.4f, 0f, 22.6f)
                close()
                moveTo(224f, 432f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                close()
                moveToRelative(-96f, -80f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -18.7f)
                curveToRelative(0f, -8.5f, 3.4f, -16.6f, 9.4f, -22.6f)
                lineToRelative(48f, -48f)
                curveToRelative(4.2f, -4.2f, 10f, -6.6f, 16f, -6.6f)
                lineToRelative(6.6f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(6.6f, 0f)
                curveToRelative(6f, 0f, 11.8f, 2.4f, 16f, 6.6f)
                lineToRelative(48f, 48f)
                curveToRelative(6f, 6f, 9.4f, 14.1f, 9.4f, 22.6f)
                lineToRelative(0f, 50.7f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-50.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-13.3f, -13.3f)
                curveToRelative(-6f, -6f, -14.1f, -9.4f, -22.6f, -9.4f)
                lineTo(128f, 352f)
                close()
            }
        }.build()
        return _GlobeOceania!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeOceania: ImageVector? = null
