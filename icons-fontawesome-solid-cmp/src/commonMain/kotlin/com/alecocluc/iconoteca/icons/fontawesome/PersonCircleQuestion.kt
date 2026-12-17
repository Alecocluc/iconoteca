package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonCircleQuestion: ImageVector
    get() {
        if (_PersonCircleQuestion != null) {
            return _PersonCircleQuestion!!
        }
        _PersonCircleQuestion = ImageVector.Builder(
            name = "PersonCircleQuestion",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 24f)
                arcToRelative(56f, 56f, 0f, true, false, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, 112f, 0f)
                close()
                moveToRelative(24f, 212.7f)
                lineTo(341f, 286.6f)
                curveToRelative(12.8f, -17.5f, 28.5f, -32.7f, 46.3f, -45f)
                lineToRelative(-56.2f, -75.7f)
                curveTo(306f, 132f, 266.3f, 112f, 224f, 112f)
                reflectiveCurveToRelative(-82f, 20f, -107.2f, 53.9f)
                lineToRelative(-70.5f, 95f)
                curveToRelative(-10.5f, 14.2f, -7.6f, 34.2f, 6.6f, 44.8f)
                reflectiveCurveToRelative(34.2f, 7.6f, 44.8f, -6.6f)
                lineTo(144f, 236.7f)
                lineTo(144f, 512f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -275.3f)
                close()
                moveTo(496f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(0f, -100f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -40f)
                close()
                moveToRelative(0f, -100f)
                curveToRelative(-11.6f, 0f, -21.3f, 8.2f, -23.5f, 19.2f)
                curveToRelative(-1.8f, 8.7f, -10.2f, 14.3f, -18.9f, 12.5f)
                reflectiveCurveToRelative(-14.3f, -10.2f, -12.5f, -18.9f)
                curveToRelative(5.2f, -25.6f, 27.8f, -44.8f, 54.9f, -44.8f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                curveToRelative(0f, 19.8f, -11.7f, 37.8f, -29.8f, 45.9f)
                lineToRelative(-10.4f, 4.6f)
                curveToRelative(-1.2f, 7.7f, -7.8f, 13.5f, -15.8f, 13.5f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                curveToRelative(0f, -11.2f, 6.6f, -21.3f, 16.8f, -25.9f)
                lineToRelative(12.4f, -5.5f)
                curveToRelative(6.6f, -2.9f, 10.8f, -9.4f, 10.8f, -16.6f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _PersonCircleQuestion!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleQuestion: ImageVector? = null
