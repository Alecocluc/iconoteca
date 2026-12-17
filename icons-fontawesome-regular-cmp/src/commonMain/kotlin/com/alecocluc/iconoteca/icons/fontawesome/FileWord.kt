package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileWord: ImageVector
    get() {
        if (_FileWord != null) {
            return _FileWord!!
        }
        _FileWord = ImageVector.Builder(
            name = "FileWord",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 48f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(224f, 67.9f)
                lineToRelative(92.1f, 92.1f)
                lineToRelative(-68.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -68.1f)
                close()
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -261.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(242.7f, 18.7f)
                curveTo(230.7f, 6.7f, 214.5f, 0f, 197.5f, 0f)
                lineTo(64f, 0f)
                close()
                moveToRelative(71.3f, 274.2f)
                curveToRelative(-3.2f, -12.9f, -16.2f, -20.7f, -29.1f, -17.5f)
                reflectiveCurveTo(85.5f, 273f, 88.7f, 285.8f)
                lineToRelative(32f, 128f)
                curveToRelative(2.5f, 10.2f, 11.4f, 17.5f, 21.9f, 18.1f)
                reflectiveCurveToRelative(20.1f, -5.7f, 23.8f, -15.5f)
                lineToRelative(25.5f, -68.1f)
                lineToRelative(25.5f, 68.1f)
                curveToRelative(3.7f, 9.8f, 13.3f, 16.1f, 23.8f, 15.5f)
                reflectiveCurveToRelative(19.4f, -7.9f, 21.9f, -18.1f)
                lineToRelative(32f, -128f)
                curveToRelative(3.2f, -12.9f, -4.6f, -25.9f, -17.5f, -29.1f)
                reflectiveCurveToRelative(-25.9f, 4.6f, -29.1f, 17.5f)
                lineToRelative(-13.3f, 53.2f)
                lineToRelative(-20.9f, -55.8f)
                curveTo(211f, 262.2f, 202f, 256f, 192f, 256f)
                reflectiveCurveToRelative(-19f, 6.2f, -22.5f, 15.6f)
                lineToRelative(-20.9f, 55.8f)
                lineToRelative(-13.3f, -53.2f)
                close()
            }
        }.build()
        return _FileWord!!
    }

@Suppress("ObjectPropertyName")
private var _FileWord: ImageVector? = null
