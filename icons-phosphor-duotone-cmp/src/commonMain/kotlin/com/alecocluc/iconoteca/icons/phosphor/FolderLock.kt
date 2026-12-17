package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderLock: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 168f)
                verticalLineToRelative(40f)
                horizontalLineTo(152f)
                verticalLineTo(168f)
                close()
                moveTo(92.69f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                horizontalLineToRelative(96f)
                lineTo(98.34f, 50.34f)
                arcTo(8f, 8f, 0f, false, false, 92.69f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 160f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-4f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 224f, 160f)
                close()
                moveToRelative(-48f, -4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(176f)
                close()
                moveToRelative(40f, 44f)
                horizontalLineTo(160f)
                verticalLineTo(176f)
                horizontalLineToRelative(56f)
                close()
                moveToRelative(0f, -128f)
                horizontalLineTo(131.31f)
                lineTo(104f, 44.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 92.69f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200.62f)
                arcTo(15.4f, 15.4f, 0f, false, false, 39.38f, 216f)
                horizontalLineToRelative(73.18f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(216f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(92.69f, 56f)
                lineToRelative(16f, 16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
            }
        }.build()
        return _FolderLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLock: ImageVector? = null
