package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GenderNonbinary: ImageVector
    get() {
        if (_GenderNonbinary != null) {
            return _GenderNonbinary!!
        }
        _GenderNonbinary = ImageVector.Builder(
            name = "GenderNonbinary",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(128f, 208f)
                arcToRelative(52f, 52f, 0f, false, true, -8f, -103.38f)
                verticalLineTo(83.82f)
                lineTo(91f, 95.43f)
                arcTo(8f, 8f, 0f, false, true, 85f, 80.57f)
                lineTo(106.46f, 72f)
                lineTo(85f, 63.43f)
                arcTo(8f, 8f, 0f, false, true, 91f, 48.57f)
                lineToRelative(37f, 14.81f)
                lineToRelative(37f, -14.81f)
                arcTo(8f, 8f, 0f, true, true, 171f, 63.43f)
                lineTo(149.54f, 72f)
                lineTo(171f, 80.57f)
                arcTo(8f, 8f, 0f, false, true, 165f, 95.43f)
                lineTo(136f, 83.82f)
                verticalLineToRelative(20.8f)
                arcTo(52f, 52f, 0f, false, true, 128f, 208f)
                close()
                moveToRelative(36f, -52f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 164f, 156f)
                close()
            }
        }.build()
        return _GenderNonbinary!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNonbinary: ImageVector? = null
