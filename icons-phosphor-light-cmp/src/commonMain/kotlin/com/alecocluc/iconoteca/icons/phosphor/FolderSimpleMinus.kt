package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimpleMinus: ImageVector
    get() {
        if (_FolderSimpleMinus != null) {
            return _FolderSimpleMinus!!
        }
        _FolderSimpleMinus = ImageVector.Builder(
            name = "FolderSimpleMinus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158f, 144f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 158f, 144f)
                close()
                moveToRelative(72f, -56f)
                verticalLineTo(200.89f)
                arcTo(13.12f, 13.12f, 0f, false, true, 216.89f, 214f)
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
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(130.67f)
                arcToRelative(14f, 14f, 0f, false, true, -8.4f, -2.8f)
                lineTo(94.53f, 62.4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.2f, -0.4f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, false, 1.11f, -1.11f)
                close()
            }
        }.build()
        return _FolderSimpleMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleMinus: ImageVector? = null
