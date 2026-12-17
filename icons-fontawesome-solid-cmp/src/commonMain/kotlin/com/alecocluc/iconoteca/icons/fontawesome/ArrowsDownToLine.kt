package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsDownToLine: ImageVector
    get() {
        if (_ArrowsDownToLine != null) {
            return _ArrowsDownToLine!!
        }
        _ArrowsDownToLine = ImageVector.Builder(
            name = "ArrowsDownToLine",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.6f, 310.6f)
                lineToRelative(-64f, 64f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineTo(96f, 274.7f)
                lineTo(96f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 242.7f)
                lineToRelative(9.4f, -9.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                close()
                moveToRelative(256f, 0f)
                lineToRelative(-64f, 64f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(9.4f, 9.4f)
                lineToRelative(0f, -242.7f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 242.7f)
                lineToRelative(9.4f, -9.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                close()
                moveTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                close()
            }
        }.build()
        return _ArrowsDownToLine!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsDownToLine: ImageVector? = null
