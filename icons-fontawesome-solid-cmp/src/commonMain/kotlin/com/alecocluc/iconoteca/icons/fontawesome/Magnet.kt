package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Magnet: ImageVector
    get() {
        if (_Magnet != null) {
            return _Magnet!!
        }
        _Magnet = ImageVector.Builder(
            name = "Magnet",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 176f)
                lineTo(0f, 288f)
                curveTo(0f, 411.7f, 100.3f, 512f, 224f, 512f)
                reflectiveCurveTo(448f, 411.7f, 448f, 288f)
                lineToRelative(0f, -112f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                reflectiveCurveToRelative(-96f, -43f, -96f, -96f)
                lineToRelative(0f, -112f)
                lineToRelative(-128f, 0f)
                close()
                moveToRelative(0f, -48f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(320f, 0f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                close()
            }
        }.build()
        return _Magnet!!
    }

@Suppress("ObjectPropertyName")
private var _Magnet: ImageVector? = null
