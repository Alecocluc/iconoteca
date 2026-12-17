package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderSimplePlus: ImageVector
    get() {
        if (_FolderSimplePlus != null) {
            return _FolderSimplePlus!!
        }
        _FolderSimplePlus = ImageVector.Builder(
            name = "FolderSimplePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 88f)
                verticalLineTo(200.89f)
                arcToRelative(7.11f, 7.11f, 0f, false, true, -7.11f, 7.11f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(93.33f)
                arcToRelative(8f, 8f, 0f, false, true, 4.8f, 1.6f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(8f, 8f, 0f, false, false, 4.8f, 1.6f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 88f)
                close()
            }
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
                moveToRelative(-56f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 160f, 144f)
                close()
            }
        }.build()
        return _FolderSimplePlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimplePlus: ImageVector? = null
