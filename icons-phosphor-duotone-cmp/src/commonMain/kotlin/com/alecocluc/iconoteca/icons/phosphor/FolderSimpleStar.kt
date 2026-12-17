package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderSimpleStar: ImageVector
    get() {
        if (_FolderSimpleStar != null) {
            return _FolderSimpleStar!!
        }
        _FolderSimpleStar = ImageVector.Builder(
            name = "FolderSimpleStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(205.6f, 183.41f)
                lineTo(213.67f, 216f)
                lineTo(184f, 198.54f)
                lineTo(154.33f, 216f)
                lineToRelative(8.07f, -32.59f)
                lineTo(136f, 161.61f)
                lineToRelative(34.65f, -2.67f)
                lineTo(184f, 128f)
                lineToRelative(13.35f, 30.94f)
                lineTo(232f, 161.61f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(93.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, 9.6f, 3.2f)
                lineTo(130.67f, 72f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(130.67f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, -9.6f, -3.2f)
                lineTo(93.33f, 64f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineToRelative(80f)
                arcTo(8f, 8f, 0f, false, true, 128f, 208f)
                close()
                moveToRelative(109.09f, -40.22f)
                lineToRelative(-22.51f, 18.59f)
                lineToRelative(6.85f, 27.71f)
                arcToRelative(8f, 8f, 0f, false, true, -11.82f, 8.81f)
                lineTo(184f, 207.82f)
                lineToRelative(-25.61f, 15.07f)
                arcToRelative(8f, 8f, 0f, false, true, -11.82f, -8.81f)
                lineToRelative(6.85f, -27.71f)
                lineToRelative(-22.51f, -18.59f)
                arcToRelative(8f, 8f, 0f, false, true, 4.47f, -14.14f)
                lineToRelative(29.84f, -2.31f)
                lineToRelative(11.43f, -26.5f)
                arcToRelative(8f, 8f, 0f, false, true, 14.7f, 0f)
                lineToRelative(11.43f, 26.5f)
                lineToRelative(29.84f, 2.31f)
                arcToRelative(8f, 8f, 0f, false, true, 4.47f, 14.14f)
                close()
                moveToRelative(-25.47f, 0.28f)
                lineToRelative(-14.89f, -1.15f)
                arcToRelative(8f, 8f, 0f, false, true, -6.73f, -4.8f)
                lineToRelative(-6f, -13.92f)
                lineToRelative(-6f, 13.92f)
                arcToRelative(8f, 8f, 0f, false, true, -6.73f, 4.8f)
                lineToRelative(-14.89f, 1.15f)
                lineToRelative(11.11f, 9.18f)
                arcToRelative(8f, 8f, 0f, false, true, 2.68f, 8.09f)
                lineToRelative(-3.5f, 14.12f)
                lineToRelative(13.27f, -7.81f)
                arcToRelative(8f, 8f, 0f, false, true, 8.12f, 0f)
                lineToRelative(13.27f, 7.81f)
                lineToRelative(-3.5f, -14.12f)
                arcToRelative(8f, 8f, 0f, false, true, 2.68f, -8.09f)
                close()
            }
        }.build()
        return _FolderSimpleStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleStar: ImageVector? = null
