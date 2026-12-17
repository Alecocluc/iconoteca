package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FloppyDiskBack: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(88.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 80f, 88.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 80f)
                horizontalLineToRelative(76f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(91.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 80f, 36.69f)
                lineTo(36.69f, 80f)
                arcTo(15.86f, 15.86f, 0f, false, false, 32f, 91.31f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(128f, 184f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 184f)
                close()
            }
        }.build()
        return _FloppyDiskBack!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDiskBack: ImageVector? = null
