package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimple: ImageVector
    get() {
        if (_FolderSimple != null) {
            return _FolderSimple!!
        }
        _FolderSimple = ImageVector.Builder(
            name = "FolderSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 74f)
                horizontalLineTo(130.67f)
                arcToRelative(2f, 2f, 0f, false, true, -1.2f, -0.4f)
                lineTo(101.73f, 52.8f)
                arcToRelative(14f, 14f, 0f, false, false, -8.4f, -2.8f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 230f, 200.89f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveToRelative(2f, 126.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(93.33f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 0.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(14f, 14f, 0f, false, false, 8.4f, 2.8f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _FolderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimple: ImageVector? = null
