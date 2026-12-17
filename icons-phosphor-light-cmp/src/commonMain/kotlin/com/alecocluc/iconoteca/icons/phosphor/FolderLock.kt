package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderLock: ImageVector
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
                moveTo(224f, 162f)
                horizontalLineTo(214f)
                verticalLineToRelative(-6f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(168f)
                arcTo(6f, 6f, 0f, false, false, 224f, 162f)
                close()
                moveToRelative(-50f, -6f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(174f)
                close()
                moveToRelative(44f, 46f)
                horizontalLineTo(158f)
                verticalLineTo(174f)
                horizontalLineToRelative(60f)
                close()
                moveTo(216f, 74f)
                horizontalLineTo(130.49f)
                lineToRelative(-27.9f, -27.9f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200.62f)
                arcTo(13.39f, 13.39f, 0f, false, false, 39.38f, 214f)
                horizontalLineToRelative(73.18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(39.38f)
                arcTo(1.4f, 1.4f, 0f, false, true, 38f, 200.62f)
                verticalLineTo(86f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(40f, 54f)
                horizontalLineTo(92.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineTo(113.51f, 74f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
            }
        }.build()
        return _FolderLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLock: ImageVector? = null
