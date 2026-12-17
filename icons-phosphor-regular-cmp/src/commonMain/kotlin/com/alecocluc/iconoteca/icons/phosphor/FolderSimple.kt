package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.FolderSimple: ImageVector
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
                moveTo(216f, 72f)
                horizontalLineTo(130.67f)
                lineTo(102.93f, 51.2f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -9.6f, -3.2f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216.89f)
                arcTo(15.13f, 15.13f, 0f, false, false, 232f, 200.89f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                horizontalLineTo(93.33f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 9.6f, 3.2f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _FolderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimple: ImageVector? = null
