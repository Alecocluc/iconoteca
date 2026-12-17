package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderPlus: ImageVector
    get() {
        if (_FolderPlus != null) {
            return _FolderPlus!!
        }
        _FolderPlus = ImageVector.Builder(
            name = "FolderPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 74f)
                horizontalLineTo(130.49f)
                lineToRelative(-27.9f, -27.9f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200.62f)
                arcTo(13.39f, 13.39f, 0f, false, false, 39.38f, 214f)
                horizontalLineTo(216.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 230f, 200.89f)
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
                moveTo(218f, 200.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(39.38f)
                arcTo(1.4f, 1.4f, 0f, false, true, 38f, 200.62f)
                verticalLineTo(86f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(158f, 144f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(150f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 158f, 144f)
                close()
            }
        }.build()
        return _FolderPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPlus: ImageVector? = null
