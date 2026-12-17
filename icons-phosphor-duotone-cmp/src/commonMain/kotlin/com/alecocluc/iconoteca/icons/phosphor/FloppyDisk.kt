package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FloppyDisk: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 91.31f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(164.69f)
                arcToRelative(8f, 8f, 0f, false, true, 5.65f, 2.34f)
                lineToRelative(43.32f, 43.31f)
                arcTo(8f, 8f, 0f, false, true, 216f, 91.31f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.31f, 80f)
                lineTo(176f, 36.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 164.69f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(91.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 219.31f, 80f)
                close()
                moveTo(168f, 208f)
                horizontalLineTo(88f)
                verticalLineTo(152f)
                horizontalLineToRelative(80f)
                close()
                moveToRelative(40f, 0f)
                horizontalLineTo(184f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(164.69f)
                lineTo(208f, 91.31f)
                close()
                moveTo(160f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, true, 160f, 72f)
                close()
            }
        }.build()
        return _FloppyDisk!!
    }

@Suppress("ObjectPropertyName")
private var _FloppyDisk: ImageVector? = null
