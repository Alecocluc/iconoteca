package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PaintBrush: ImageVector
    get() {
        if (_PaintBrush != null) {
            return _PaintBrush!!
        }
        _PaintBrush = ImageVector.Builder(
            name = "PaintBrush",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.5f, 10.3f)
                lineTo(259.1f, 158f)
                curveToRelative(-29.1f, 19.4f, -47.6f, 50.9f, -50.6f, 85.3f)
                curveToRelative(62.3f, 12.8f, 111.4f, 61.9f, 124.3f, 124.3f)
                curveToRelative(34.5f, -3f, 65.9f, -21.5f, 85.3f, -50.6f)
                lineTo(565.7f, 95.5f)
                curveToRelative(6.7f, -10.1f, 10.3f, -21.9f, 10.3f, -34.1f)
                curveToRelative(0f, -33.9f, -27.5f, -61.4f, -61.4f, -61.4f)
                curveToRelative(-12.1f, 0f, -24f, 3.6f, -34.1f, 10.3f)
                close()
                moveTo(288f, 400f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                reflectiveCurveTo(64f, 338.1f, 64f, 400f)
                curveToRelative(0f, 3.9f, 0.2f, 7.8f, 0.6f, 11.6f)
                curveToRelative(1.8f, 17.5f, -10.2f, 36.4f, -27.8f, 36.4f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(144f, 0f)
                curveToRelative(61.9f, 0f, 112f, -50.1f, 112f, -112f)
                close()
            }
        }.build()
        return _PaintBrush!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush: ImageVector? = null
