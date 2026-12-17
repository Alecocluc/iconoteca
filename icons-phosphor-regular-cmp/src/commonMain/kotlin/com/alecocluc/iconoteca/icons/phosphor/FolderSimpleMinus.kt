package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.FolderSimpleMinus: ImageVector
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
                moveTo(160f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 160f, 144f)
                close()
                moveToRelative(72f, -56f)
                verticalLineTo(200.89f)
                arcTo(15.13f, 15.13f, 0f, false, true, 216.89f, 216f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(93.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, 9.6f, 3.2f)
                lineTo(130.67f, 72f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 88f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(130.67f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, -9.6f, -3.2f)
                lineTo(93.33f, 64f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _FolderSimpleMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleMinus: ImageVector? = null
