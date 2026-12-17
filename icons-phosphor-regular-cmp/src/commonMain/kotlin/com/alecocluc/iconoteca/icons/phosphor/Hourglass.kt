package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Hourglass: ImageVector
    get() {
        if (_Hourglass != null) {
            return _Hourglass!!
        }
        _Hourglass = ImageVector.Builder(
            name = "Hourglass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(76f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, 6.4f, 12.8f)
                lineTo(114.67f, 128f)
                lineTo(62.4f, 167.2f)
                arcTo(16.07f, 16.07f, 0f, false, false, 56f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(180.36f)
                arcToRelative(16.09f, 16.09f, 0f, false, false, -6.35f, -12.77f)
                lineTo(141.27f, 128f)
                lineToRelative(52.38f, -39.6f)
                arcTo(16.05f, 16.05f, 0f, false, false, 200f, 75.64f)
                close()
                moveTo(184f, 216f)
                horizontalLineTo(72f)
                verticalLineTo(180f)
                lineToRelative(56f, -42f)
                lineToRelative(56f, 42.35f)
                close()
                moveToRelative(0f, -140.36f)
                lineTo(128f, 118f)
                lineTo(72f, 76f)
                verticalLineTo(40f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _Hourglass!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass: ImageVector? = null
