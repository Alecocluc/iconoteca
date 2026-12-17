package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToggleOff: ImageVector
    get() {
        if (_ToggleOff != null) {
            return _ToggleOff!!
        }
        _ToggleOff = ImageVector.Builder(
            name = "ToggleOff",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 128f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                reflectiveCurveTo(454.7f, 384f, 384f, 384f)
                lineToRelative(-192f, 0f)
                curveToRelative(-70.7f, 0f, -128f, -57.3f, -128f, -128f)
                reflectiveCurveToRelative(57.3f, -128f, 128f, -128f)
                lineToRelative(192f, 0f)
                close()
                moveTo(576f, 256f)
                curveToRelative(0f, -106f, -86f, -192f, -192f, -192f)
                lineTo(192f, 64f)
                curveTo(86f, 64f, 0f, 150f, 0f, 256f)
                reflectiveCurveTo(86f, 448f, 192f, 448f)
                lineToRelative(192f, 0f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                close()
                moveTo(192f, 336f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
            }
        }.build()
        return _ToggleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleOff: ImageVector? = null
