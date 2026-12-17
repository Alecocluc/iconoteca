package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FloppyDiskBack: ImageVector
    get() {
        if (_FloppyDiskBack != null) {
            return _FloppyDiskBack!!
        }
        _FloppyDiskBack = ImageVector.Builder(
            name = "FloppyDiskBack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(91.31f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, 3.51f)
                lineTo(39.52f, 82.83f)
                arcTo(11.9f, 11.9f, 0f, false, false, 36f, 91.31f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(91.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.82f)
                lineTo(88.48f, 45.17f)
                arcTo(4f, 4f, 0f, false, true, 91.31f, 44f)
                horizontalLineTo(172f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(44f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-84f, -92f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 180f)
                close()
            }
        }.build()
        return _FloppyDiskBack!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDiskBack: ImageVector? = null
