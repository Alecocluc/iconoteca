package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.FolderNotchPlus: ImageVector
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
            ) {
                moveTo(128f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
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
                arcTo(8f, 8f, 0f, false, true, 128f, 120f)
                close()
                moveTo(232f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(93.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, 9.6f, 3.2f)
                lineTo(130.67f, 72f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 88f)
                close()
                moveTo(40f, 96f)
                horizontalLineTo(93.33f)
                lineToRelative(21.34f, -16f)
                lineTo(93.33f, 64f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, -8f)
                horizontalLineTo(130.67f)
                lineToRelative(-27.74f, 20.8f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, -9.6f, 3.2f)
                horizontalLineTo(40f)
                verticalLineToRelative(88f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _FolderNotchPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchPlus: ImageVector? = null
