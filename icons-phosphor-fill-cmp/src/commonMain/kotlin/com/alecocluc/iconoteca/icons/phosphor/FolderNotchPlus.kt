package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FolderNotchPlus: ImageVector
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
                moveTo(216f, 72f)
                horizontalLineTo(130.66f)
                lineTo(102.92f, 51.2f)
                arcTo(16f, 16f, 0f, false, false, 93.34f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(40f, 96f)
                verticalLineTo(64f)
                horizontalLineTo(93.34f)
                lineToRelative(21.33f, 16f)
                lineTo(93.33f, 96f)
                close()
                moveToRelative(112f, 64f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _FolderNotchPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchPlus: ImageVector? = null
