package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TimerOff: ImageVector
    get() {
        if (_TimerOff != null) {
            return _TimerOff!!
        }
        _TimerOff = ImageVector.Builder(
            name = "TimerOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(2f, 5f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1.17f)
                lineToRelative(6.98f, 6.98f)
                arcToRelative(8.963f, 8.963f, 0f, false, false, -0.95f, -9.76f)
                lineToRelative(0.75f, -0.75f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-0.01f, -0.01f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-0.75f, 0.75f)
                arcTo(8.962f, 8.962f, 0f, false, false, 12f, 4f)
                curveToRelative(-1.48f, 0f, -2.89f, 0.38f, -4.13f, 1.04f)
                lineToRelative(3.36f, 3.36f)
                curveToRelative(0.18f, -0.24f, 0.45f, -0.4f, 0.77f, -0.4f)
                close()
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.72f, 2.72f)
                curveTo(3.73f, 9.09f, 3.05f, 10.86f, 3f, 12.76f)
                arcToRelative(8.998f, 8.998f, 0f, false, false, 14.38f, 7.45f)
                lineToRelative(1.69f, 1.69f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _TimerOff!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff: ImageVector? = null
