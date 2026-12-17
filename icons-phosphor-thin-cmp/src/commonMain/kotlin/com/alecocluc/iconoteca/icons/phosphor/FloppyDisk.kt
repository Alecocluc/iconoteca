package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FloppyDisk: ImageVector
    get() {
        if (_FloppyDisk != null) {
            return _FloppyDisk!!
        }
        _FloppyDisk = ImageVector.Builder(
            name = "FloppyDisk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 82.83f)
                lineTo(173.17f, 39.51f)
                arcTo(11.93f, 11.93f, 0f, false, false, 164.69f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(91.31f)
                arcTo(11.93f, 11.93f, 0f, false, false, 216.49f, 82.83f)
                close()
                moveTo(172f, 212f)
                horizontalLineTo(84f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(40f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(180f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(60f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(164.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineToRelative(43.32f, 43.32f)
                arcTo(4f, 4f, 0f, false, true, 212f, 91.31f)
                close()
                moveTo(156f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(56f)
                arcTo(4f, 4f, 0f, false, true, 156f, 72f)
                close()
            }
        }.build()
        return _FloppyDisk!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDisk: ImageVector? = null
