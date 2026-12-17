package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Helicopter: ImageVector
    get() {
        if (_Helicopter != null) {
            return _Helicopter!!
        }
        _Helicopter = ImageVector.Builder(
            name = "Helicopter",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 32f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(152f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-220.8f, 0f)
                lineToRelative(-32.8f, -39.4f)
                curveTo(69.9f, 83.2f, 63.1f, 80f, 56f, 80f)
                lineTo(24f, 80f)
                curveTo(15.7f, 80f, 8f, 84.3f, 3.6f, 91.4f)
                reflectiveCurveToRelative(-4.8f, 15.9f, -1.1f, 23.4f)
                lineToRelative(48f, 96f)
                curveTo(54.6f, 218.9f, 62.9f, 224f, 72f, 224f)
                lineToRelative(107.8f, 0f)
                lineToRelative(104f, 143.1f)
                curveToRelative(15.1f, 20.7f, 39.1f, 32.9f, 64.7f, 32.9f)
                lineToRelative(75.5f, 0f)
                curveToRelative(75.1f, 0f, 136f, -60.9f, 136f, -136f)
                reflectiveCurveTo(499.1f, 128f, 424f, 128f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(152f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(176f, 32f)
                close()
                moveTo(376f, 192f)
                lineToRelative(48f, 0f)
                curveToRelative(39.8f, 0f, 72f, 32.2f, 72f, 72f)
                reflectiveCurveToRelative(-32.2f, 72f, -72f, 72f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -144f)
                close()
                moveTo(552f, 416f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                lineToRelative(-272f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(272f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _Helicopter!!
    }

@Suppress("ObjectPropertyName")
private var _Helicopter: ImageVector? = null
