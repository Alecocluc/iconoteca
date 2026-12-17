package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderStar: ImageVector
    get() {
        if (_FolderStar != null) {
            return _FolderStar!!
        }
        _FolderStar = ImageVector.Builder(
            name = "FolderStar",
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
                moveTo(120.56f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(216f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(131.31f)
                lineTo(104f, 44.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 92.69f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200.62f)
                arcTo(15.4f, 15.4f, 0f, false, false, 39.38f, 216f)
                horizontalLineToRelative(81.18f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(92.69f, 56f)
                lineToRelative(16f, 16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveTo(239.63f, 159.2f)
                arcToRelative(8f, 8f, 0f, false, false, -7f, -5.56f)
                lineToRelative(-29.84f, -2.31f)
                lineToRelative(-11.43f, -26.5f)
                arcToRelative(8f, 8f, 0f, false, false, -14.7f, 0f)
                lineToRelative(-11.43f, 26.5f)
                lineToRelative(-29.84f, 2.31f)
                arcToRelative(8f, 8f, 0f, false, false, -4.47f, 14.14f)
                lineToRelative(22.51f, 18.59f)
                lineToRelative(-6.85f, 27.71f)
                arcToRelative(8f, 8f, 0f, false, false, 11.82f, 8.81f)
                lineTo(184f, 207.82f)
                lineToRelative(25.61f, 15.07f)
                arcToRelative(8f, 8f, 0f, false, false, 11.82f, -8.81f)
                lineToRelative(-6.85f, -27.71f)
                lineToRelative(22.51f, -18.59f)
                arcTo(8f, 8f, 0f, false, false, 239.63f, 159.2f)
                close()
                moveToRelative(-39.12f, 18f)
                arcToRelative(8f, 8f, 0f, false, false, -2.68f, 8.09f)
                lineToRelative(3.5f, 14.12f)
                lineToRelative(-13.27f, -7.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.12f, 0f)
                lineToRelative(-13.27f, 7.81f)
                lineToRelative(3.5f, -14.12f)
                arcToRelative(8f, 8f, 0f, false, false, -2.68f, -8.09f)
                lineToRelative(-11.11f, -9.18f)
                lineToRelative(14.89f, -1.15f)
                arcToRelative(8f, 8f, 0f, false, false, 6.73f, -4.8f)
                lineToRelative(6f, -13.92f)
                lineToRelative(6f, 13.92f)
                arcToRelative(8f, 8f, 0f, false, false, 6.73f, 4.8f)
                lineToRelative(14.89f, 1.15f)
                close()
            }
        }.build()
        return _FolderStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderStar: ImageVector? = null
