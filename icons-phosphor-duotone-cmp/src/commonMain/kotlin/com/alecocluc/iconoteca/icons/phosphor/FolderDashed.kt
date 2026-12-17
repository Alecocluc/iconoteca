package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderDashed: ImageVector
    get() {
        if (_FolderDashed != null) {
            return _FolderDashed!!
        }
        _FolderDashed = ImageVector.Builder(
            name = "FolderDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 80f)
                horizontalLineTo(32f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(92.69f)
                arcToRelative(8f, 8f, 0f, false, true, 5.65f, 2.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(39.38f)
                arcTo(15.4f, 15.4f, 0f, false, true, 24f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 96f, 208f)
                close()
                moveToRelative(64f, -8f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(64f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16.89f)
                arcTo(15.13f, 15.13f, 0f, false, false, 232f, 200.89f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 224f, 144f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(24f, 80f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, true, 104f, 44.69f)
                lineToRelative(29.66f, 29.65f)
                arcTo(8f, 8f, 0f, false, true, 128f, 88f)
                horizontalLineTo(32f)
                arcTo(8f, 8f, 0f, false, true, 24f, 80f)
                close()
                moveToRelative(16f, -8f)
                horizontalLineToRelative(68.69f)
                lineToRelative(-16f, -16f)
                horizontalLineTo(40f)
                close()
                moveToRelative(-8f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, false, 32f, 160f)
                close()
            }
        }.build()
        return _FolderDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDashed: ImageVector? = null
