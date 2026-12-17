package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HeartHalf: ImageVector
    get() {
        if (_HeartHalf != null) {
            return _HeartHalf!!
        }
        _HeartHalf = ImageVector.Builder(
            name = "HeartHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 72f)
                verticalLineTo(216f)
                reflectiveCurveTo(24f, 160f, 24f, 94f)
                arcTo(54f, 54f, 0f, false, true, 78f, 40f)
                curveTo(100.59f, 40f, 119.94f, 52.31f, 128f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 32f)
                curveToRelative(-20.65f, 0f, -38.73f, 8.88f, -50f, 23.89f)
                curveTo(116.73f, 40.88f, 98.65f, 32f, 78f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 70f, 103.79f, 126.67f, 108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                curveTo(136.21f, 220.67f, 240f, 164f, 240f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, false, 178f, 32f)
                close()
                moveTo(32f, 94f)
                arcTo(46.06f, 46.06f, 0f, false, true, 78f, 48f)
                curveToRelative(18.91f, 0f, 34.86f, 9.79f, 42f, 25.65f)
                verticalLineTo(202f)
                curveTo(93.59f, 185.44f, 32f, 141.78f, 32f, 94f)
                close()
                moveTo(136f, 202f)
                verticalLineTo(73.65f)
                curveTo(143.14f, 57.79f, 159.09f, 48f, 178f, 48f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                curveTo(224f, 141.71f, 162.42f, 185.41f, 136f, 202f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
