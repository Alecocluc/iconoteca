package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FloppyDisk: ImageVector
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
                moveTo(222.14f, 77.17f)
                lineTo(178.83f, 33.86f)
                arcTo(19.86f, 19.86f, 0f, false, false, 164.69f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(91.31f)
                arcTo(19.86f, 19.86f, 0f, false, false, 222.14f, 77.17f)
                close()
                moveTo(164f, 204f)
                horizontalLineTo(92f)
                verticalLineTo(156f)
                horizontalLineToRelative(72f)
                close()
                moveToRelative(40f, 0f)
                horizontalLineTo(188f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(52f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(163f)
                lineToRelative(41f, 41f)
                close()
                moveTo(164f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(56f)
                arcTo(12f, 12f, 0f, false, true, 164f, 80f)
                close()
            }
        }.build()
        return _FloppyDisk!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDisk: ImageVector? = null
