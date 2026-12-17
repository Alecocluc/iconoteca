package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimpleLock: ImageVector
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
                moveTo(230f, 88f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(130.67f)
                arcToRelative(14f, 14f, 0f, false, true, -8.4f, -2.8f)
                lineTo(94.53f, 62.4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.2f, -0.4f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 40f, 50f)
                horizontalLineTo(93.33f)
                arcToRelative(14f, 14f, 0f, false, true, 8.4f, 2.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.2f, 0.4f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 88f)
                close()
                moveToRelative(0f, 80f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                arcToRelative(26f, 26f, 0f, false, true, 52f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                arcTo(6f, 6f, 0f, false, true, 230f, 168f)
                close()
                moveToRelative(-56f, -6f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(-6f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                close()
                moveToRelative(44f, 12f)
                horizontalLineTo(158f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(60f)
                close()
            }
        }.build()
        return _FolderSimpleLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleLock: ImageVector? = null
