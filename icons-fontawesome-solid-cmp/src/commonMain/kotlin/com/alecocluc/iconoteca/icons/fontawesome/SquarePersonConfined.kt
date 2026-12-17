package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquarePersonConfined: ImageVector
    get() {
        if (_SquarePersonConfined != null) {
            return _SquarePersonConfined!!
        }
        _SquarePersonConfined = ImageVector.Builder(
            name = "SquarePersonConfined",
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
                moveToRelative(96f, 112f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveToRelative(80f, 104f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 102.1f)
                curveToRelative(0f, 36.4f, -29.5f, 65.9f, -65.9f, 65.9f)
                curveToRelative(-17.5f, 0f, -34.3f, -6.9f, -46.6f, -19.3f)
                lineToRelative(-54.7f, -54.7f)
                lineToRelative(-28.1f, 56.3f)
                curveToRelative(-7.9f, 15.8f, -27.1f, 22.2f, -42.9f, 14.3f)
                reflectiveCurveToRelative(-22.2f, -27.1f, -14.3f, -42.9f)
                lineToRelative(48f, -96f)
                curveToRelative(4.6f, -9.2f, 13.3f, -15.6f, 23.5f, -17.3f)
                reflectiveCurveToRelative(20.5f, 1.7f, 27.8f, 9f)
                lineToRelative(41.4f, 41.4f)
                lineToRelative(0f, -58.7f)
                close()
            }
        }.build()
        return _SquarePersonConfined!!
    }

@Suppress("ObjectPropertyName")
private var _SquarePersonConfined: ImageVector? = null
