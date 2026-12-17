package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Dna: ImageVector
    get() {
        if (_Dna != null) {
            return _Dna!!
        }
        _Dna = ImageVector.Builder(
            name = "Dna",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(204.5f)
                arcToRelative(63.67f, 63.67f, 0f, false, false, -35.38f, -57.25f)
                lineToRelative(-48.4f, -24.19f)
                arcTo(79.58f, 79.58f, 0f, false, true, 56f, 51.5f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(51.5f)
                arcToRelative(63.67f, 63.67f, 0f, false, false, 35.38f, 57.25f)
                lineToRelative(48.4f, 24.19f)
                arcTo(79.58f, 79.58f, 0f, false, true, 200f, 204.5f)
                close()
                moveTo(163.18f, 192f)
                horizontalLineTo(83f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8.53f)
                arcTo(8.19f, 8.19f, 0f, false, true, 83.25f, 176f)
                horizontalLineTo(149.7f)
                arcToRelative(4f, 4f, 0f, false, false, 2.75f, -6.9f)
                arcToRelative(48.24f, 48.24f, 0f, false, false, -11f, -7.53f)
                lineTo(97f, 139.31f)
                arcToRelative(8f, 8f, 0f, false, false, -8.31f, 0.71f)
                horizontalLineToRelative(0f)
                arcTo(80.27f, 80.27f, 0f, false, false, 56f, 204.5f)
                verticalLineToRelative(27.23f)
                arcTo(8.18f, 8.18f, 0f, false, false, 63.47f, 240f)
                arcTo(8f, 8f, 0f, false, false, 72f, 232f)
                verticalLineTo(216f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineToRelative(-3.5f)
                arcToRelative(48.76f, 48.76f, 0f, false, false, -0.9f, -9.32f)
                arcTo(4f, 4f, 0f, false, false, 163.18f, 192f)
                close()
                moveTo(191.47f, 16f)
                arcTo(8.18f, 8.18f, 0f, false, false, 184f, 24.27f)
                verticalLineTo(40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(3.5f)
                arcToRelative(48.76f, 48.76f, 0f, false, false, 0.9f, 9.32f)
                arcTo(4f, 4f, 0f, false, false, 92.82f, 64f)
                horizontalLineToRelative(79.93f)
                arcTo(8.19f, 8.19f, 0f, false, true, 181f, 71.47f)
                arcTo(8f, 8f, 0f, false, true, 173f, 80f)
                horizontalLineTo(106.3f)
                arcToRelative(4f, 4f, 0f, false, false, -2.75f, 6.9f)
                arcToRelative(48.24f, 48.24f, 0f, false, false, 11f, 7.53f)
                lineTo(159f, 116.69f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 8.31f, -0.72f)
                horizontalLineToRelative(0f)
                arcTo(80.27f, 80.27f, 0f, false, false, 200f, 51.5f)
                verticalLineTo(24f)
                arcTo(8f, 8f, 0f, false, false, 191.47f, 16f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null
