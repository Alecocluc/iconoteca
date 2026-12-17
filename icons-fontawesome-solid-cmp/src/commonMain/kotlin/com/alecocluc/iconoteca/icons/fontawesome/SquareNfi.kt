package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquareNfi: ImageVector
    get() {
        if (_SquareNfi != null) {
            return _SquareNfi!!
        }
        _SquareNfi = ImageVector.Builder(
            name = "SquareNfi",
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
                moveTo(93f, 172.3f)
                lineToRelative(35f, 63f)
                lineToRelative(0f, -51.4f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 10.9f, -7.4f, 20.5f, -18f, 23.2f)
                reflectiveCurveToRelative(-21.7f, -2f, -27f, -11.6f)
                lineToRelative(-35f, -63f)
                lineToRelative(0f, 51.4f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -10.9f, 7.4f, -20.5f, 18f, -23.2f)
                reflectiveCurveToRelative(21.7f, 2f, 27f, 11.6f)
                close()
                moveTo(208f, 184f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -144f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _SquareNfi!!
    }

@Suppress("ObjectPropertyName")
private var _SquareNfi: ImageVector? = null
