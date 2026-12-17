package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TextHeight: ImageVector
    get() {
        if (_TextHeight != null) {
            return _TextHeight!!
        }
        _TextHeight = ImageVector.Builder(
            name = "TextHeight",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 32f)
                curveTo(17.9f, 32f, 0f, 49.9f, 0f, 72f)
                lineToRelative(0f, 56f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 320f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -320f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -56f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineTo(40f, 32f)
                close()
                moveTo(438.6f, 361.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(64f, 64f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(64f, -64f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-9.4f, 9.4f)
                lineToRelative(0f, -229.5f)
                lineToRelative(9.4f, 9.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-64f, -64f)
                curveToRelative(-6f, -6f, -14.1f, -9.4f, -22.6f, -9.4f)
                reflectiveCurveToRelative(-16.6f, 3.4f, -22.6f, 9.4f)
                lineToRelative(-64f, 64f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(9.4f, -9.4f)
                lineToRelative(0f, 229.5f)
                lineToRelative(-9.4f, -9.4f)
                close()
            }
        }.build()
        return _TextHeight!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeight: ImageVector? = null
