package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots32: ImageVector
    get() {
        if (_SineWaveDots32 != null) {
            return _SineWaveDots32!!
        }
        _SineWaveDots32 = ImageVector.Builder(
            name = "SineWaveDots32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                curveToRelative(1.11f, 0f, 1.92f, 0.73f, 2.48f, 1.55f)
                arcToRelative(12.6f, 12.6f, 0f, false, true, 1.44f, 3.2f)
                curveToRelative(0.8f, 2.51f, 1.44f, 5.83f, 2.06f, 9.06f)
                arcToRelative(83.16f, 83.16f, 0f, false, false, 2f, 8.82f)
                curveToRelative(0.39f, 1.19f, 0.78f, 2.1f, 1.18f, 2.69f)
                curveToRelative(0.42f, 0.6f, 0.7f, 0.68f, 0.84f, 0.68f)
                reflectiveCurveToRelative(0.42f, -0.08f, 0.84f, -0.68f)
                curveToRelative(0.4f, -0.6f, 0.8f, -1.5f, 1.18f, -2.69f)
                curveToRelative(0.46f, -1.43f, 0.86f, -3.16f, 1.25f, -5.02f)
                arcToRelative(4f, 4f, 0f, true, true, 1.96f, 0.38f)
                curveToRelative(-0.4f, 1.92f, -0.82f, 3.73f, -1.3f, 5.25f)
                arcToRelative(12.6f, 12.6f, 0f, false, true, -1.45f, 3.2f)
                curveTo(22.92f, 29.28f, 22.11f, 30f, 21f, 30f)
                curveToRelative(-1.11f, 0f, -1.92f, -0.73f, -2.48f, -1.55f)
                arcToRelative(12.6f, 12.6f, 0f, false, true, -1.44f, -3.2f)
                curveToRelative(-0.8f, -2.51f, -1.44f, -5.83f, -2.06f, -9.06f)
                arcToRelative(83.16f, 83.16f, 0f, false, false, -2f, -8.82f)
                curveToRelative(-0.38f, -1.19f, -0.78f, -2.1f, -1.18f, -2.69f)
                curveToRelative(-0.42f, -0.6f, -0.7f, -0.68f, -0.84f, -0.68f)
                reflectiveCurveToRelative(-0.42f, 0.08f, -0.84f, 0.68f)
                curveToRelative(-0.4f, 0.6f, -0.8f, 1.5f, -1.18f, 2.69f)
                arcToRelative(51.4f, 51.4f, 0f, false, false, -1.25f, 5.02f)
                arcToRelative(4f, 4f, 0f, true, true, -1.96f, -0.38f)
                curveToRelative(0.4f, -1.92f, 0.82f, -3.73f, 1.3f, -5.25f)
                curveToRelative(0.4f, -1.25f, 0.87f, -2.38f, 1.45f, -3.2f)
                curveTo(9.08f, 2.72f, 9.89f, 2f, 11f, 2f)
                close()
                moveToRelative(15f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(6f, 14f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _SineWaveDots32!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots32: ImageVector? = null
