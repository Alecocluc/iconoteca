package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsLeftRightToLine: ImageVector
    get() {
        if (_ArrowsLeftRightToLine != null) {
            return _ArrowsLeftRightToLine!!
        }
        _ArrowsLeftRightToLine = ImageVector.Builder(
            name = "ArrowsLeftRightToLine",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 110.3f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(390.6f, 342.6f)
                lineToRelative(64f, -64f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-64f, -64f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(9.4f, 9.4f)
                lineToRelative(-133.5f, 0f)
                lineToRelative(9.4f, -9.4f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-64f, 64f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                reflectiveCurveToRelative(3.4f, 16.6f, 9.4f, 22.6f)
                lineToRelative(64f, 64f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-9.4f, -9.4f)
                lineToRelative(133.5f, 0f)
                lineToRelative(-9.4f, 9.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                close()
                moveTo(576f, 128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -256f)
                close()
            }
        }.build()
        return _ArrowsLeftRightToLine!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRightToLine: ImageVector? = null
