package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Stamp: ImageVector
    get() {
        if (_Stamp != null) {
            return _Stamp!!
        }
        _Stamp = ImageVector.Builder(
            name = "Stamp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(312f, 201.8f)
                curveToRelative(0f, -17.4f, 9.2f, -33.2f, 19.9f, -47f)
                curveToRelative(12.6f, -16.2f, 20.1f, -36.6f, 20.1f, -58.8f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                curveToRelative(0f, 22.1f, 7.5f, 42.5f, 20.1f, 58.8f)
                curveToRelative(10.7f, 13.8f, 19.9f, 29.6f, 19.9f, 47f)
                curveToRelative(0f, 29.9f, -24.3f, 54.2f, -54.2f, 54.2f)
                lineTo(112f, 256f)
                curveToRelative(-61.9f, 0f, -112f, 50.1f, -112f, 112f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(416f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                lineToRelative(-33.8f, 0f)
                curveToRelative(-29.9f, 0f, -54.2f, -24.3f, -54.2f, -54.2f)
                close()
                moveTo(56f, 464f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(400f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(56f, 464f)
                close()
            }
        }.build()
        return _Stamp!!
    }

@Suppress("ObjectPropertyName")
private var _Stamp: ImageVector? = null
