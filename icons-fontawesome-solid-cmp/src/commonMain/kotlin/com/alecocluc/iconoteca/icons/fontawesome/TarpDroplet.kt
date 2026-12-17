package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TarpDroplet: ImageVector
    get() {
        if (_TarpDroplet != null) {
            return _TarpDroplet!!
        }
        _TarpDroplet = ImageVector.Builder(
            name = "TarpDroplet",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 160f)
                curveToRelative(35.3f, 0f, 64f, -26.9f, 64f, -60f)
                curveToRelative(0f, -24f, -33.7f, -70.1f, -52.2f, -93.5f)
                curveToRelative(-6.1f, -7.7f, -17.5f, -7.7f, -23.6f, 0f)
                curveToRelative(-18.5f, 23.4f, -52.2f, 69.5f, -52.2f, 93.5f)
                curveToRelative(0f, 33.1f, 28.7f, 60f, 64f, 60f)
                close()
                moveTo(368f, 96f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                reflectiveCurveTo(144f, 157.9f, 144f, 96f)
                curveToRelative(0f, -11.1f, 1.6f, -21.9f, 4.6f, -32f)
                lineTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(277.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineTo(493.3f, 322.7f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(512f, 128f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-84.6f, 0f)
                curveToRelative(3f, 10.1f, 4.6f, 20.9f, 4.6f, 32f)
                close()
                moveToRelative(85.5f, 176f)
                lineTo(336f, 389.5f)
                lineTo(336f, 296f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(93.5f, 0f)
                close()
                moveTo(96f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _TarpDroplet!!
    }

@Suppress("ObjectPropertyName")
private var _TarpDroplet: ImageVector? = null
