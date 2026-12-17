package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderNotchPlus: ImageVector
    get() {
        if (_FolderNotchPlus != null) {
            return _FolderNotchPlus!!
        }
        _FolderNotchPlus = ImageVector.Builder(
            name = "FolderNotchPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 80f)
                lineTo(98.13f, 102.4f)
                arcToRelative(8f, 8f, 0f, false, true, -4.8f, 1.6f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(93.33f)
                arcToRelative(8f, 8f, 0f, false, true, 4.8f, 1.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 72f)
                horizontalLineTo(130.67f)
                lineTo(102.93f, 51.2f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -9.6f, -3.2f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(40f, 64f)
                horizontalLineTo(93.33f)
                lineToRelative(21.34f, 16f)
                lineTo(93.33f, 96f)
                horizontalLineTo(40f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(112f)
                horizontalLineTo(93.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 9.6f, -3.2f)
                lineTo(130.67f, 88f)
                horizontalLineTo(216f)
                close()
                moveToRelative(-80f, -72f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _FolderNotchPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchPlus: ImageVector? = null
