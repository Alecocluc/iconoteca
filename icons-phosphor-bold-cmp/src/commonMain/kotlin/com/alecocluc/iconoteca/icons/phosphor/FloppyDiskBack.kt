package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FloppyDiskBack: ImageVector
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
                moveTo(208f, 28f)
                horizontalLineTo(91.31f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -14.14f, 5.86f)
                lineTo(33.86f, 77.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 28f, 91.31f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(93f)
                lineTo(93f, 52f)
                horizontalLineToRelative(71f)
                verticalLineTo(76f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(52f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(-76f, -88f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _FloppyDiskBack!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDiskBack: ImageVector? = null
