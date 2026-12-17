package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TimerOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 20f)
                curveToRelative(1.47f, 0f, 2.83f, -0.45f, 3.95f, -1.22f)
                lineTo(6.22f, 9.05f)
                arcTo(6.945f, 6.945f, 0f, false, false, 5f, 13f)
                curveToRelative(0f, 3.87f, 3.13f, 7f, 7f, 7f)
                close()
                moveToRelative(0f, -14f)
                curveToRelative(-0.94f, 0f, -1.83f, 0.19f, -2.65f, 0.52f)
                lineTo(11f, 8.17f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.17f)
                lineToRelative(5.48f, 5.48f)
                curveToRelative(0.33f, -0.82f, 0.52f, -1.71f, 0.52f, -2.65f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(3f, 5f)
                curveToRelative(3.87f, 0f, 7f, 3.13f, 7f, 7f)
                curveToRelative(0f, 0.94f, -0.19f, 1.83f, -0.52f, 2.65f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(8.963f, 8.963f, 0f, false, false, -0.95f, -9.76f)
                lineToRelative(1.42f, -1.42f)
                curveToRelative(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f)
                lineToRelative(-1.42f, 1.42f)
                arcToRelative(8.962f, 8.962f, 0f, false, false, -9.77f, -0.96f)
                lineToRelative(1.5f, 1.5f)
                arcTo(7.07f, 7.07f, 0f, false, true, 12f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                verticalLineToRelative(0.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(8f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(3.4f, 3.4f)
                arcToRelative(8.994f, 8.994f, 0f, false, false, 12.59f, 12.59f)
                lineToRelative(2.4f, 2.4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-3.87f, 0f, -7f, -3.13f, -7f, -7f)
                curveToRelative(0f, -1.47f, 0.45f, -2.83f, 1.22f, -3.95f)
                lineToRelative(9.73f, 9.73f)
                arcTo(6.945f, 6.945f, 0f, false, true, 12f, 20f)
                close()
            }
        }.build()
        return _TimerOff!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff: ImageVector? = null
