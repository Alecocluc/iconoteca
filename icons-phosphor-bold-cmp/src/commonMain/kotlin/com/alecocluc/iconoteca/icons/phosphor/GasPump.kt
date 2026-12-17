package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GasPump: ImageVector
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
                moveTo(247.8f, 66.83f)
                lineTo(228.49f, 47.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(230.83f, 83.8f)
                arcTo(4f, 4f, 0f, false, true, 232f, 86.63f)
                verticalLineTo(166f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(128f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(180f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 44f, 56f)
                verticalLineTo(204f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(180f)
                verticalLineTo(124f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(38f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                verticalLineTo(86.63f)
                arcTo(27.81f, 27.81f, 0f, false, false, 247.8f, 66.83f)
                close()
                moveTo(68f, 204f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(204f)
                close()
                moveToRelative(72f, -92f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 140f, 112f)
                close()
            }
        }.build()
        return _GasPump!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump: ImageVector? = null
