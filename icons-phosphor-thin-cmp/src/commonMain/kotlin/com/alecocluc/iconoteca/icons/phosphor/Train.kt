package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Train: ImageVector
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
                moveTo(184f, 28f)
                horizontalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 44f, 56f)
                verticalLineTo(184f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(88f)
                lineTo(68.8f, 237.6f)
                arcToRelative(4f, 4f, 0f, true, false, 6.4f, 4.8f)
                lineTo(98f, 212f)
                horizontalLineToRelative(60f)
                lineToRelative(22.8f, 30.4f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, -4.8f)
                lineTo(168f, 212f)
                horizontalLineToRelative(16f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(56f)
                arcTo(28f, 28f, 0f, false, false, 184f, 28f)
                close()
                moveTo(52f, 124f)
                verticalLineTo(76f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(80f, -48f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(48f)
                horizontalLineTo(132f)
                close()
                moveTo(72f, 36f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(68f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 72f, 36f)
                close()
                moveTo(184f, 204f)
                horizontalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(132f)
                horizontalLineTo(204f)
                verticalLineToRelative(52f)
                arcTo(20f, 20f, 0f, false, true, 184f, 204f)
                close()
                moveTo(92f, 172f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 172f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 172f)
                close()
            }
        }.build()
        return _Train!!
    }

@Suppress("ObjectPropertyName")
private var _Train: ImageVector? = null
