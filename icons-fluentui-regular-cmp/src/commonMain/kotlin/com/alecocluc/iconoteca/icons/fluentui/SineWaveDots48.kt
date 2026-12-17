package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots48: ImageVector
    get() {
        if (_SineWaveDots48 != null) {
            return _SineWaveDots48!!
        }
        _SineWaveDots48 = ImageVector.Builder(
            name = "SineWaveDots48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4f)
                curveToRelative(1.5f, 0f, 2.6f, 1.02f, 3.36f, 2.17f)
                arcToRelative(18.25f, 18.25f, 0f, false, true, 1.99f, 4.57f)
                curveToRelative(1.12f, 3.6f, 2f, 8.37f, 2.88f, 13.03f)
                curveToRelative(0.88f, 4.71f, 1.74f, 9.32f, 2.8f, 12.75f)
                curveToRelative(0.54f, 1.72f, 1.1f, 3.05f, 1.69f, 3.93f)
                curveToRelative(0.6f, 0.9f, 1.03f, 1.05f, 1.28f, 1.05f)
                reflectiveCurveToRelative(0.68f, -0.16f, 1.28f, -1.05f)
                curveToRelative(0.59f, -0.88f, 1.15f, -2.21f, 1.68f, -3.93f)
                curveToRelative(0.62f, -2f, 1.17f, -4.4f, 1.7f, -7f)
                arcToRelative(6f, 6f, 0f, true, true, 2.46f, 0.48f)
                arcToRelative(76.96f, 76.96f, 0f, false, true, -1.77f, 7.26f)
                curveToRelative(-0.56f, 1.8f, -1.2f, 3.4f, -1.99f, 4.57f)
                curveTo(33.6f, 42.98f, 32.5f, 44f, 31f, 44f)
                curveToRelative(-1.5f, 0f, -2.6f, -1.02f, -3.36f, -2.17f)
                arcToRelative(18.25f, 18.25f, 0f, false, true, -1.99f, -4.57f)
                curveToRelative(-1.12f, -3.6f, -2f, -8.37f, -2.88f, -13.03f)
                curveToRelative(-0.88f, -4.71f, -1.74f, -9.32f, -2.8f, -12.75f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, -1.69f, -3.93f)
                curveToRelative(-0.6f, -0.9f, -1.03f, -1.05f, -1.28f, -1.05f)
                reflectiveCurveToRelative(-0.68f, 0.16f, -1.28f, 1.05f)
                curveToRelative(-0.59f, 0.88f, -1.15f, 2.2f, -1.68f, 3.93f)
                curveToRelative(-0.63f, 2f, -1.18f, 4.4f, -1.7f, 7f)
                arcTo(6f, 6f, 0f, true, true, 9.88f, 18f)
                arcToRelative(76.97f, 76.97f, 0f, false, true, 1.77f, -7.26f)
                curveToRelative(0.56f, -1.8f, 1.2f, -3.4f, 1.99f, -4.57f)
                curveTo(14.4f, 5.02f, 15.5f, 4f, 17f, 4f)
                close()
                moveToRelative(-7f, 16.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(28f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _SineWaveDots48!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots48: ImageVector? = null
