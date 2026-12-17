package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowDownUpAcrossLine: ImageVector
    get() {
        if (_ArrowDownUpAcrossLine != null) {
            return _ArrowDownUpAcrossLine!!
        }
        _ArrowDownUpAcrossLine = ImageVector.Builder(
            name = "ArrowDownUpAcrossLine",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(265.4f, 105.4f)
                lineToRelative(96f, -96f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-41.4f, -41.4f)
                lineToRelative(0f, 114.7f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 114.7f)
                lineToRelative(41.4f, -41.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-96f, -96f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineTo(96f, 402.7f)
                lineTo(96f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, -114.7f)
                lineToRelative(-41.4f, 41.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                close()
                moveTo(416f, 336f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -144f)
                lineToRelative(64f, 0f)
                close()
                moveTo(96f, 176f)
                lineTo(96f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 144f)
                lineToRelative(-64f, 0f)
                close()
            }
        }.build()
        return _ArrowDownUpAcrossLine!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownUpAcrossLine: ImageVector? = null
