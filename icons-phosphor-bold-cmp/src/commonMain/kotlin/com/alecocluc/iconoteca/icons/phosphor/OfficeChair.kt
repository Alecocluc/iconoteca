package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.OfficeChair: ImageVector
    get() {
        if (_OfficeChair != null) {
            return _OfficeChair!!
        }
        _OfficeChair = ImageVector.Builder(
            name = "OfficeChair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(226.6f)
                arcTo(52.09f, 52.09f, 0f, false, true, 176f, 180f)
                horizontalLineTo(140f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(220f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                horizontalLineToRelative(20f)
                verticalLineTo(180f)
                horizontalLineTo(80f)
                arcToRelative(52.09f, 52.09f, 0f, false, true, -50.6f, -40f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(24f)
                arcTo(12f, 12f, 0f, false, true, 252f, 128f)
                close()
                moveTo(72.82f, 133f)
                arcToRelative(20f, 20f, 0f, false, true, -4.59f, -16f)
                lineTo(81.8f, 29f)
                arcToRelative(19.91f, 19.91f, 0f, false, true, 19.79f, -17f)
                horizontalLineToRelative(52.82f)
                arcTo(19.91f, 19.91f, 0f, false, true, 174.2f, 29f)
                lineToRelative(13.57f, 88f)
                arcTo(20f, 20f, 0f, false, true, 168f, 140f)
                horizontalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 72.82f, 133f)
                close()
                moveToRelative(19.85f, -17f)
                horizontalLineToRelative(70.66f)
                lineTo(151f, 36f)
                horizontalLineTo(105f)
                close()
            }
        }.build()
        return _OfficeChair!!
    }

@Suppress("ObjectPropertyName")
private var _OfficeChair: ImageVector? = null
