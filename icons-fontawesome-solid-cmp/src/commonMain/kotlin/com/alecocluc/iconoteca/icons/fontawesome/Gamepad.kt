package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Gamepad: ImageVector
    get() {
        if (_Gamepad != null) {
            return _Gamepad!!
        }
        _Gamepad = ImageVector.Builder(
            name = "Gamepad",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 64f)
                curveToRelative(106f, 0f, 192f, 86f, 192f, 192f)
                reflectiveCurveTo(554f, 448f, 448f, 448f)
                lineToRelative(-256f, 0f)
                curveTo(86f, 448f, 0f, 362f, 0f, 256f)
                reflectiveCurveTo(86f, 64f, 192f, 64f)
                lineToRelative(256f, 0f)
                close()
                moveTo(192f, 176f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveToRelative(240f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(64f, -96f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
            }
        }.build()
        return _Gamepad!!
    }

@Suppress("ObjectPropertyName")
private var _Gamepad: ImageVector? = null
