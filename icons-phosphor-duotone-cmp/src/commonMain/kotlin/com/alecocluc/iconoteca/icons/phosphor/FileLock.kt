package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileLock: ImageVector
    get() {
        if (_FileLock != null) {
            return _FileLock!!
        }
        _FileLock = ImageVector.Builder(
            name = "FileLock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(48f, 184f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(40f)
                horizontalLineTo(48f)
                close()
                moveTo(152f, 32f)
                verticalLineTo(88f)
                horizontalLineToRelative(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 176f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-4f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 120f, 176f)
                close()
                moveToRelative(-48f, -4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(72f)
                close()
                moveToRelative(40f, 44f)
                horizontalLineTo(56f)
                verticalLineTo(192f)
                horizontalLineToRelative(56f)
                close()
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileLock!!
    }

@Suppress("ObjectPropertyName")
private var _FileLock: ImageVector? = null
