package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ForkKnife: ImageVector
    get() {
        if (_ForkKnife != null) {
            return _ForkKnife!!
        }
        _ForkKnife = ImageVector.Builder(
            name = "ForkKnife",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 88f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(220f, 40f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                arcToRelative(273.23f, 273.23f, 0f, false, true, 7.33f, -57.82f)
                curveTo(157.42f, 68.42f, 176.76f, 40.33f, 203.27f, 29f)
                arcTo(12f, 12f, 0f, false, true, 220f, 40f)
                close()
                moveTo(196f, 62.92f)
                curveTo(182.6f, 77f, 175f, 98f, 170.77f, 115.38f)
                arcTo(254.41f, 254.41f, 0f, false, false, 164.55f, 156f)
                horizontalLineTo(196f)
                close()
                moveTo(128f, 39f)
                arcTo(12f, 12f, 0f, false, false, 104f, 41f)
                lineToRelative(4f, 47.46f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                lineTo(56f, 41f)
                arcTo(12f, 12f, 0f, true, false, 32f, 39f)
                lineTo(28f, 87f)
                curveToRelative(0f, 0.34f, 0f, 0.67f, 0f, 1f)
                arcToRelative(52.1f, 52.1f, 0f, false, false, 40f, 50.59f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(138.59f)
                arcTo(52.1f, 52.1f, 0f, false, false, 132f, 88f)
                curveToRelative(0f, -0.33f, 0f, -0.66f, 0f, -1f)
                close()
            }
        }.build()
        return _ForkKnife!!
    }

@Suppress("ObjectPropertyName")
private var _ForkKnife: ImageVector? = null
