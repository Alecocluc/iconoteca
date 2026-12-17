package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessPawn: ImageVector
    get() {
        if (_ChessPawn != null) {
            return _ChessPawn!!
        }
        _ChessPawn = ImageVector.Builder(
            name = "ChessPawn",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                curveToRelative(66.3f, 0f, 120f, 53.7f, 120f, 120f)
                curveToRelative(0f, 27f, -8.9f, 51.9f, -24f, 72f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-10.7f, 0f)
                lineToRelative(26.7f, 160f)
                lineToRelative(56.2f, 70.3f)
                curveToRelative(5f, 6.3f, 7.8f, 14.1f, 7.8f, 22.2f)
                curveToRelative(0f, 19.6f, -15.9f, 35.5f, -35.5f, 35.5f)
                lineTo(51.5f, 512f)
                curveToRelative(-19.6f, 0f, -35.5f, -15.9f, -35.5f, -35.5f)
                curveToRelative(0f, -8.1f, 2.7f, -15.9f, 7.8f, -22.2f)
                lineTo(80f, 384f)
                lineTo(106.7f, 224f)
                lineTo(96f, 224f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                curveToRelative(-15.1f, -20.1f, -24f, -45f, -24f, -72f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                close()
            }
        }.build()
        return _ChessPawn!!
    }

@Suppress("ObjectPropertyName")
private var _ChessPawn: ImageVector? = null
