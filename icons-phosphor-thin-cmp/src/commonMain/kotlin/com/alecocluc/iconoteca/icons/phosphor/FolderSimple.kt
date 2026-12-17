package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimple: ImageVector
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
                moveTo(216f, 76f)
                horizontalLineTo(130.67f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -0.8f)
                lineTo(100.53f, 54.4f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -7.2f, -2.4f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216.89f)
                arcTo(11.12f, 11.12f, 0f, false, false, 228f, 200.89f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveToRelative(4f, 124.89f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -3.11f, 3.11f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(93.33f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 7.2f, 2.4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _FolderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimple: ImageVector? = null
