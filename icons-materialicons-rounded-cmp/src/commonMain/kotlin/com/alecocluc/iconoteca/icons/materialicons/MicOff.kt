package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MicOff: ImageVector
    get() {
        if (_MicOff != null) {
            return _MicOff!!
        }
        _MicOff = ImageVector.Builder(
            name = "MicOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 10.6f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                curveToRelative(-1.54f, 0f, -2.79f, 1.16f, -2.96f, 2.65f)
                lineTo(15f, 10.6f)
                close()
                moveToRelative(3.08f, 0.4f)
                curveToRelative(-0.41f, 0f, -0.77f, 0.3f, -0.83f, 0.71f)
                curveToRelative(-0.05f, 0.32f, -0.12f, 0.64f, -0.22f, 0.93f)
                lineToRelative(1.27f, 1.27f)
                curveToRelative(0.3f, -0.6f, 0.52f, -1.25f, 0.63f, -1.94f)
                arcToRelative(0.857f, 0.857f, 0f, false, false, -0.85f, -0.97f)
                close()
                moveTo(3.71f, 3.56f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(9f, 10.27f)
                verticalLineToRelative(0.43f)
                curveToRelative(0f, 1.19f, 0.6f, 2.32f, 1.63f, 2.91f)
                curveToRelative(0.75f, 0.43f, 1.41f, 0.44f, 2.02f, 0.31f)
                lineToRelative(1.66f, 1.66f)
                curveToRelative(-0.71f, 0.33f, -1.5f, 0.52f, -2.31f, 0.52f)
                curveToRelative(-2.54f, 0f, -4.88f, -1.77f, -5.25f, -4.39f)
                arcToRelative(0.839f, 0.839f, 0f, false, false, -0.83f, -0.71f)
                curveToRelative(-0.52f, 0f, -0.92f, 0.46f, -0.85f, 0.97f)
                curveToRelative(0.46f, 2.96f, 2.96f, 5.3f, 5.93f, 5.75f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.28f)
                arcToRelative(7.13f, 7.13f, 0f, false, false, 2.55f, -0.9f)
                lineToRelative(3.49f, 3.49f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(5.12f, 3.56f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _MicOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff: ImageVector? = null
