package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimpleLock: ImageVector
    get() {
        if (_FolderSimpleLock != null) {
            return _FolderSimpleLock!!
        }
        _FolderSimpleLock = ImageVector.Builder(
            name = "FolderSimpleLock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 88f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                horizontalLineTo(130.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, -12f, -4f)
                lineTo(92f, 68f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 40f, 44f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, 12f, 4f)
                lineTo(132f, 68f)
                horizontalLineToRelative(84f)
                arcTo(20f, 20f, 0f, false, true, 236f, 88f)
                close()
                moveToRelative(0f, 76f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 236f, 164f)
                close()
                moveToRelative(-56f, -12f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(32f, 24f)
                horizontalLineTo(164f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _FolderSimpleLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleLock: ImageVector? = null
