package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimplePlus: ImageVector
    get() {
        if (_FolderSimplePlus != null) {
            return _FolderSimplePlus!!
        }
        _FolderSimplePlus = ImageVector.Builder(
            name = "FolderSimplePlus",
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
                horizontalLineTo(216.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 236f, 200.89f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveToRelative(-4f, 128f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                lineToRelative(26.67f, 20f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, 4f)
                horizontalLineTo(212f)
                close()
                moveToRelative(-84f, -88f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(120f)
                arcTo(12f, 12f, 0f, false, true, 128f, 108f)
                close()
            }
        }.build()
        return _FolderSimplePlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimplePlus: ImageVector? = null
