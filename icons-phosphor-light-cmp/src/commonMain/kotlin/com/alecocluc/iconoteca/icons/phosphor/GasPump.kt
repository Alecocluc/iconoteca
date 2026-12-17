package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GasPump: ImageVector
    get() {
        if (_GasPump != null) {
            return _GasPump!!
        }
        _GasPump = ImageVector.Builder(
            name = "GasPump",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.56f, 71.07f)
                lineTo(220.24f, 51.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(19.31f, 19.32f)
                arcTo(9.93f, 9.93f, 0f, false, true, 234f, 86.63f)
                verticalLineTo(168f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                verticalLineTo(128f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(174f)
                verticalLineTo(56f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(72f)
                arcTo(22f, 22f, 0f, false, false, 50f, 56f)
                verticalLineTo(210f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(174f)
                verticalLineTo(118f)
                horizontalLineToRelative(18f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(40f)
                arcToRelative(22f, 22f, 0f, false, false, 44f, 0f)
                verticalLineTo(86.63f)
                arcTo(21.88f, 21.88f, 0f, false, false, 239.56f, 71.07f)
                close()
                moveTo(62f, 210f)
                verticalLineTo(56f)
                arcTo(10f, 10f, 0f, false, true, 72f, 46f)
                horizontalLineToRelative(80f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(210f)
                close()
                moveToRelative(80f, -98f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 142f, 112f)
                close()
            }
        }.build()
        return _GasPump!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump: ImageVector? = null
