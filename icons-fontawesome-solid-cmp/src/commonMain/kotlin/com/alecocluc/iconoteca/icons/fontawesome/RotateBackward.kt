package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RotateBackward: ImageVector
    get() {
        if (_RotateBackward != null) {
            return _RotateBackward!!
        }
        _RotateBackward = ImageVector.Builder(
            name = "RotateBackward",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 192f)
                lineToRelative(144f, 0f)
                curveToRelative(9.7f, 0f, 18.5f, -5.8f, 22.2f, -14.8f)
                reflectiveCurveToRelative(1.7f, -19.3f, -5.2f, -26.2f)
                lineToRelative(-46.7f, -46.7f)
                curveToRelative(75.3f, -58.6f, 184.3f, -53.3f, 253.5f, 15.9f)
                curveToRelative(75f, 75f, 75f, 196.5f, 0f, 271.5f)
                reflectiveCurveToRelative(-196.5f, 75f, -271.5f, 0f)
                curveToRelative(-10.2f, -10.2f, -19f, -21.3f, -26.4f, -33f)
                curveToRelative(-9.5f, -14.9f, -29.3f, -19.3f, -44.2f, -9.8f)
                reflectiveCurveToRelative(-19.3f, 29.3f, -9.8f, 44.2f)
                curveTo(49.7f, 408.7f, 61.4f, 423.5f, 75f, 437f)
                curveTo(175f, 537f, 337f, 537f, 437f, 437f)
                reflectiveCurveTo(537f, 175f, 437f, 75f)
                curveTo(342.8f, -19.3f, 193.3f, -24.7f, 92.7f, 58.8f)
                lineTo(41f, 7f)
                curveTo(34.1f, 0.2f, 23.8f, -1.9f, 14.8f, 1.8f)
                reflectiveCurveTo(0f, 14.3f, 0f, 24f)
                lineTo(0f, 168f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                close()
            }
        }.build()
        return _RotateBackward!!
    }

@Suppress("ObjectPropertyName")
private var _RotateBackward: ImageVector? = null
