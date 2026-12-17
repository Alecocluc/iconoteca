package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderNotchPlus: ImageVector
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
                moveTo(216f, 68f)
                horizontalLineTo(132f)
                lineTo(105.33f, 48f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12f, -4f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveTo(44f, 68f)
                horizontalLineTo(92f)
                lineToRelative(16f, 12f)
                lineTo(92f, 92f)
                horizontalLineTo(44f)
                close()
                moveTo(212f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(116f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, -4f)
                lineTo(132f, 92f)
                horizontalLineToRelative(80f)
                close()
                moveToRelative(-72f, -72f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _FolderNotchPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchPlus: ImageVector? = null
