package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sigma: ImageVector
    get() {
        if (_Sigma != null) {
            return _Sigma!!
        }
        _Sigma = ImageVector.Builder(
            name = "Sigma",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(64f)
                lineToRelative(64f, -80f)
                lineTo(64f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 72f)
                verticalLineTo(56f)
                horizontalLineTo(80.65f)
                lineToRelative(53.6f, 67f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 10f)
                lineToRelative(-53.6f, 67f)
                horizontalLineTo(184f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -6.25f, -13f)
                lineToRelative(60f, -75f)
                lineToRelative(-60f, -75f)
                arcTo(8f, 8f, 0f, false, true, 64f, 40f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _Sigma!!
    }

@Suppress("ObjectPropertyName")
private var _Sigma: ImageVector? = null
