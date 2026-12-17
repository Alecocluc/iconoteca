package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PesoSign: ImageVector
    get() {
        if (_PesoSign != null) {
            return _PesoSign!!
        }
        _PesoSign = ImageVector.Builder(
            name = "PesoSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 32f)
                curveTo(94.3f, 32f, 80f, 46.3f, 80f, 64f)
                lineToRelative(0f, 64f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                curveToRelative(65.6f, 0f, 122f, -39.5f, 146.7f, -96f)
                lineToRelative(37.3f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-24.8f, 0f)
                curveToRelative(0.5f, -5.3f, 0.8f, -10.6f, 0.8f, -16f)
                reflectiveCurveToRelative(-0.3f, -10.7f, -0.8f, -16f)
                lineToRelative(24.8f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-37.3f, 0f)
                curveTo(362f, 71.5f, 305.6f, 32f, 240f, 32f)
                lineTo(112f, 32f)
                close()
                moveToRelative(199.6f, 96f)
                lineToRelative(-167.6f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(28.4f, 0f, 54f, 12.4f, 71.6f, 32f)
                close()
                moveTo(144f, 176f)
                lineToRelative(190.7f, 0f)
                curveToRelative(0.9f, 5.2f, 1.3f, 10.5f, 1.3f, 16f)
                reflectiveCurveToRelative(-0.5f, 10.8f, -1.3f, 16f)
                lineToRelative(-190.7f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(167.6f, 80f)
                curveToRelative(-17.6f, 19.6f, -43.1f, 32f, -71.6f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(167.6f, 0f)
                close()
            }
        }.build()
        return _PesoSign!!
    }

@Suppress("ObjectPropertyName")
private var _PesoSign: ImageVector? = null
