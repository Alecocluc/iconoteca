package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserDoctor: ImageVector
    get() {
        if (_UserDoctor != null) {
            return _UserDoctor!!
        }
        _UserDoctor = ImageVector.Builder(
            name = "UserDoctor",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 8f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, 240f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, -240f)
                close()
                moveToRelative(60f, 312.8f)
                curveToRelative(-5.4f, -0.5f, -11f, -0.8f, -16.6f, -0.8f)
                lineToRelative(-86.9f, 0f)
                curveToRelative(-5.6f, 0f, -11.1f, 0.3f, -16.6f, 0.8f)
                lineToRelative(0f, 67.5f)
                curveToRelative(16.5f, 7.6f, 28f, 24.3f, 28f, 43.6f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                reflectiveCurveToRelative(-48f, -21.5f, -48f, -48f)
                curveToRelative(0f, -19.4f, 11.5f, -36.1f, 28f, -43.6f)
                lineToRelative(0f, -58.4f)
                curveTo(61f, 353f, 16f, 413.6f, 16f, 484.6f)
                curveTo(16f, 499.7f, 28.3f, 512f, 43.4f, 512f)
                lineToRelative(361.1f, 0f)
                curveToRelative(15.1f, 0f, 27.4f, -12.3f, 27.4f, -27.4f)
                curveToRelative(0f, -71f, -45f, -131.5f, -108f, -154.6f)
                lineToRelative(0f, 37.4f)
                curveToRelative(23.3f, 8.2f, 40f, 30.5f, 40f, 56.6f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                reflectiveCurveToRelative(-20f, 9f, -20f, 20f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.1f, 16.7f, -48.3f, 40f, -56.6f)
                lineToRelative(0f, -46.6f)
                close()
            }
        }.build()
        return _UserDoctor!!
    }

@Suppress("ObjectPropertyName")
private var _UserDoctor: ImageVector? = null
