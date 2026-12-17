package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowRotateForward: ImageVector
    get() {
        if (_ArrowRotateForward != null) {
            return _ArrowRotateForward!!
        }
        _ArrowRotateForward = ImageVector.Builder(
            name = "ArrowRotateForward",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(436.7f, 74.7f)
                lineTo(448f, 85.4f)
                lineTo(448f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(47.9f, 0f)
                lineToRelative(-7.6f, -7.2f)
                curveToRelative(-0.2f, -0.2f, -0.4f, -0.4f, -0.6f, -0.6f)
                curveToRelative(-75f, -75f, -196.5f, -75f, -271.5f, 0f)
                reflectiveCurveToRelative(-75f, 196.5f, 0f, 271.5f)
                reflectiveCurveToRelative(196.5f, 75f, 271.5f, 0f)
                curveToRelative(8.2f, -8.2f, 15.5f, -16.9f, 21.9f, -26.1f)
                curveToRelative(10.1f, -14.5f, 30.1f, -18f, 44.6f, -7.9f)
                reflectiveCurveToRelative(18f, 30.1f, 7.9f, 44.6f)
                curveToRelative(-8.5f, 12.2f, -18.2f, 23.8f, -29.1f, 34.7f)
                curveToRelative(-100f, 100f, -262.1f, 100f, -362f, 0f)
                reflectiveCurveTo(-25f, 175f, 75f, 75f)
                curveToRelative(99.9f, -99.9f, 261.7f, -100f, 361.7f, -0.3f)
                close()
            }
        }.build()
        return _ArrowRotateForward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateForward: ImageVector? = null
