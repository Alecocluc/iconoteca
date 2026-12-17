package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Train: ImageVector
    get() {
        if (_Train != null) {
            return _Train!!
        }
        _Train = ImageVector.Builder(
            name = "Train",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 24f)
                horizontalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 40f, 56f)
                verticalLineTo(184f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(8f)
                lineTo(65.6f, 235.2f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.6f)
                lineTo(100f, 216f)
                horizontalLineToRelative(56f)
                lineToRelative(21.6f, 28.8f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                lineTo(176f, 216f)
                horizontalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(56f)
                arcTo(32f, 32f, 0f, false, false, 184f, 24f)
                close()
                moveTo(84f, 184f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 184f)
                close()
                moveToRelative(36f, -64f)
                horizontalLineTo(56f)
                verticalLineTo(80f)
                horizontalLineToRelative(64f)
                close()
                moveToRelative(52f, 64f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 184f)
                close()
                moveToRelative(28f, -64f)
                horizontalLineTo(136f)
                verticalLineTo(80f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _Train!!
    }

@Suppress("ObjectPropertyName")
private var _Train: ImageVector? = null
