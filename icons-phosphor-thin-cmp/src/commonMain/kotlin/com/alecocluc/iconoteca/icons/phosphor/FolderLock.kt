package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderLock: ImageVector
    get() {
        if (_FolderLock != null) {
            return _FolderLock!!
        }
        _FolderLock = ImageVector.Builder(
            name = "FolderLock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 164f)
                horizontalLineTo(212f)
                verticalLineToRelative(-8f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, false, 224f, 164f)
                close()
                moveToRelative(-52f, -8f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(172f)
                close()
                moveToRelative(48f, 48f)
                horizontalLineTo(156f)
                verticalLineTo(172f)
                horizontalLineToRelative(64f)
                close()
                moveTo(216f, 76f)
                horizontalLineTo(129.66f)
                lineTo(101.17f, 47.51f)
                arcTo(12f, 12f, 0f, false, false, 92.69f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200.62f)
                arcTo(11.4f, 11.4f, 0f, false, false, 39.38f, 212f)
                horizontalLineToRelative(73.18f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(39.38f)
                arcTo(3.39f, 3.39f, 0f, false, true, 36f, 200.62f)
                verticalLineTo(84f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(92.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineTo(118.34f, 76f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
            }
        }.build()
        return _FolderLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLock: ImageVector? = null
