package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowRotateBackward: ImageVector
    get() {
        if (_ArrowRotateBackward != null) {
            return _ArrowRotateBackward!!
        }
        _ArrowRotateBackward = ImageVector.Builder(
            name = "ArrowRotateBackward",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 64f)
                curveToRelative(-56.8f, 0f, -107.9f, 24.7f, -143.1f, 64f)
                lineToRelative(47.1f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 192f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                reflectiveCurveTo(64f, 14.3f, 64f, 32f)
                lineToRelative(0f, 54.7f)
                curveTo(110.9f, 33.6f, 179.5f, 0f, 256f, 0f)
                curveTo(397.4f, 0f, 512f, 114.6f, 512f, 256f)
                reflectiveCurveTo(397.4f, 512f, 256f, 512f)
                curveToRelative(-87f, 0f, -163.9f, -43.4f, -210.1f, -109.7f)
                curveToRelative(-10.1f, -14.5f, -6.6f, -34.4f, 7.9f, -44.6f)
                reflectiveCurveToRelative(34.4f, -6.6f, 44.6f, 7.9f)
                curveToRelative(34.8f, 49.8f, 92.4f, 82.3f, 157.6f, 82.3f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                reflectiveCurveTo(362f, 64f, 256f, 64f)
                close()
            }
        }.build()
        return _ArrowRotateBackward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateBackward: ImageVector? = null
