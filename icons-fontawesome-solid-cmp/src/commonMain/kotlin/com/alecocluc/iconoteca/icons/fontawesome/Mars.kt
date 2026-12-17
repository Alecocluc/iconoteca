package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mars: ImageVector
    get() {
        if (_Mars != null) {
            return _Mars!!
        }
        _Mars = ImageVector.Builder(
            name = "Mars",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineTo(480f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -50.7f)
                lineToRelative(-95f, 95f)
                curveToRelative(19.5f, 28.4f, 31f, 62.7f, 31f, 99.8f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                reflectiveCurveTo(32f, 401.2f, 32f, 304f)
                reflectiveCurveTo(110.8f, 128f, 208f, 128f)
                curveToRelative(37f, 0f, 71.4f, 11.4f, 99.8f, 31f)
                lineToRelative(95f, -95f)
                lineToRelative(-50.7f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(208f, 416f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
            }
        }.build()
        return _Mars!!
    }

@Suppress("ObjectPropertyName")
private var _Mars: ImageVector? = null
