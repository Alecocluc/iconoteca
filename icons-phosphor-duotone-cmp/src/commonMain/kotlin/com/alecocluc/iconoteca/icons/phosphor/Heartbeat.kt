package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Heartbeat: ImageVector
    get() {
        if (_Heartbeat != null) {
            return _Heartbeat!!
        }
        _Heartbeat = ImageVector.Builder(
            name = "Heartbeat",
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
                arcTo(54f, 54f, 0f, false, true, 78f, 40f)
                curveToRelative(22.59f, 0f, 41.94f, 12.31f, 50f, 32f)
                curveToRelative(8.06f, -19.69f, 27.41f, -32f, 50f, -32f)
                arcTo(54f, 54f, 0f, false, true, 232f, 94f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 136f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(67.72f)
                lineTo(81.34f, 99.56f)
                arcToRelative(8f, 8f, 0f, false, true, 13.32f, 0f)
                lineToRelative(25.34f, 38f)
                lineToRelative(9.34f, -14f)
                arcTo(8f, 8f, 0f, false, true, 136f, 120f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(140.28f)
                lineToRelative(-13.62f, 20.44f)
                arcToRelative(8f, 8f, 0f, false, true, -13.32f, 0f)
                lineTo(88f, 118.42f)
                lineToRelative(-9.34f, 14f)
                arcTo(8f, 8f, 0f, false, true, 72f, 136f)
                close()
                moveTo(178f, 32f)
                curveToRelative(-20.65f, 0f, -38.73f, 8.88f, -50f, 23.89f)
                curveTo(116.73f, 40.88f, 98.65f, 32f, 78f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 0.75f, 0f, 1.5f, 0f, 2.25f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, -0.5f)
                curveToRelative(0f, -0.58f, 0f, -1.17f, 0f, -1.75f)
                arcTo(46.06f, 46.06f, 0f, false, true, 78f, 48f)
                curveToRelative(19.45f, 0f, 35.78f, 10.36f, 42.6f, 27f)
                arcToRelative(8f, 8f, 0f, false, false, 14.8f, 0f)
                curveToRelative(6.82f, -16.67f, 23.15f, -27f, 42.6f, -27f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                curveToRelative(0f, 53.61f, -77.76f, 102.15f, -96f, 112.8f)
                curveToRelative(-10.83f, -6.31f, -42.63f, -26f, -66.68f, -52.21f)
                arcToRelative(8f, 8f, 0f, true, false, -11.8f, 10.82f)
                curveToRelative(31.17f, 34f, 72.93f, 56.68f, 74.69f, 57.63f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                curveTo(136.21f, 220.66f, 240f, 164f, 240f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, false, 178f, 32f)
                close()
            }
        }.build()
        return _Heartbeat!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbeat: ImageVector? = null
