package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HeartBreak: ImageVector
    get() {
        if (_HeartBreak != null) {
            return _HeartBreak!!
        }
        _HeartBreak = ImageVector.Builder(
            name = "HeartBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 94f)
                curveToRelative(0f, 66f, -104f, 122f, -104f, 122f)
                reflectiveCurveTo(24f, 160f, 24f, 94f)
                arcToRelative(54f, 54f, 0f, false, true, 92.18f, -38.18f)
                lineTo(128f, 67.63f)
                lineToRelative(11.82f, -11.81f)
                arcTo(54f, 54f, 0f, false, true, 232f, 94f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 32f)
                arcToRelative(61.6f, 61.6f, 0f, false, false, -43.84f, 18.16f)
                lineTo(128f, 56.32f)
                lineToRelative(-6.16f, -6.16f)
                arcTo(62f, 62f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 70f, 103.79f, 126.67f, 108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                curveTo(136.21f, 220.67f, 240f, 164f, 240f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, false, 178f, 32f)
                close()
                moveTo(128f, 206.8f)
                curveTo(109.74f, 196.16f, 32f, 147.69f, 32f, 94f)
                arcToRelative(46f, 46f, 0f, false, true, 78.53f, -32.53f)
                lineToRelative(6.16f, 6.16f)
                lineTo(106.34f, 78f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.31f)
                lineToRelative(24.53f, 24.53f)
                lineToRelative(-16.53f, 16.52f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(22.18f, -22.19f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.31f)
                lineTo(123.31f, 83.63f)
                lineToRelative(22.16f, -22.16f)
                arcTo(46f, 46f, 0f, false, true, 224f, 94f)
                curveTo(224f, 147.61f, 146.24f, 196.15f, 128f, 206.8f)
                close()
            }
        }.build()
        return _HeartBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBreak: ImageVector? = null
