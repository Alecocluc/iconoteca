package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimpleLock: ImageVector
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
                moveTo(228f, 88f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(130.67f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, -7.2f, -2.4f)
                lineTo(95.73f, 60.8f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, -0.8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(93.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 7.2f, 2.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, 0.8f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 88f)
                close()
                moveToRelative(0f, 80f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-8f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 228f, 168f)
                close()
                moveToRelative(-56f, -4f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                close()
                moveToRelative(48f, 8f)
                horizontalLineTo(156f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _FolderSimpleLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleLock: ImageVector? = null
