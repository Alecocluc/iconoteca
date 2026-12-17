package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Heart: ImageVector
    get() {
        if (_Heart != null) {
            return _Heart!!
        }
        _Heart = ImageVector.Builder(
            name = "Heart",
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
                moveTo(178f, 32f)
                curveToRelative(-20.65f, 0f, -38.73f, 8.88f, -50f, 23.89f)
                curveTo(116.73f, 40.88f, 98.65f, 32f, 78f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 70f, 103.79f, 126.66f, 108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                curveTo(136.21f, 220.66f, 240f, 164f, 240f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, false, 178f, 32f)
                close()
                moveTo(128f, 206.8f)
                curveTo(109.74f, 196.16f, 32f, 147.69f, 32f, 94f)
                arcTo(46.06f, 46.06f, 0f, false, true, 78f, 48f)
                curveToRelative(19.45f, 0f, 35.78f, 10.36f, 42.6f, 27f)
                arcToRelative(8f, 8f, 0f, false, false, 14.8f, 0f)
                curveToRelative(6.82f, -16.67f, 23.15f, -27f, 42.6f, -27f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                curveTo(224f, 147.61f, 146.24f, 196.15f, 128f, 206.8f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
