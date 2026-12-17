package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BitcoinSign: ImageVector
    get() {
        if (_BitcoinSign != null) {
            return _BitcoinSign!!
        }
        _BitcoinSign = ImageVector.Builder(
            name = "BitcoinSign",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 24f)
                curveTo(64f, 10.7f, 74.7f, 0f, 88f, 0f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 41.1f)
                curveToRelative(54.3f, 7.8f, 96f, 54.4f, 96f, 110.9f)
                curveToRelative(0f, 24.2f, -7.7f, 46.6f, -20.7f, 64.9f)
                curveToRelative(31.7f, 19.8f, 52.7f, 55f, 52.7f, 95.1f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(-22.3f, 0f)
                curveTo(18.7f, 448f, 0f, 429.3f, 0f, 406.3f)
                lineTo(0f, 101.6f)
                curveTo(0f, 80.8f, 16.8f, 64f, 37.6f, 64f)
                lineTo(64f, 64f)
                lineTo(64f, 24f)
                close()
                moveToRelative(0f, 200f)
                lineToRelative(112f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, 96f)
                close()
                moveToRelative(112f, 64f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(144f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineToRelative(-32f, 0f)
                close()
            }
        }.build()
        return _BitcoinSign!!
    }

@Suppress("ObjectPropertyName")
private var _BitcoinSign: ImageVector? = null
