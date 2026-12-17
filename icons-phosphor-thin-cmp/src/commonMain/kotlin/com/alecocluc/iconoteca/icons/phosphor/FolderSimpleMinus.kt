package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimpleMinus: ImageVector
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
                moveTo(156f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 156f, 144f)
                close()
                moveToRelative(72f, -56f)
                verticalLineTo(200.89f)
                arcTo(11.12f, 11.12f, 0f, false, true, 216.89f, 212f)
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
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(130.67f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, -7.2f, -2.4f)
                lineTo(95.73f, 60.8f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, -0.8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216.89f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, 3.11f, -3.11f)
                close()
            }
        }.build()
        return _FolderSimpleMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleMinus: ImageVector? = null
