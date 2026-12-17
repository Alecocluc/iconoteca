package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimpleStar: ImageVector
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
            ) {
                moveTo(36f, 64f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(93.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 7.2f, 2.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, 0.8f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(130.67f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, -7.2f, -2.4f)
                lineTo(95.73f, 60.8f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, -0.8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 36f, 64f)
                close()
                moveTo(234.55f, 164.7f)
                lineToRelative(-24.46f, 20.19f)
                lineTo(217.55f, 215f)
                arcToRelative(4f, 4f, 0f, false, true, -1.49f, 4.17f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, -2.39f, 0.79f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -0.55f)
                lineTo(184f, 203.18f)
                lineToRelative(-27.64f, 16.27f)
                arcToRelative(4f, 4f, 0f, false, true, -5.91f, -4.41f)
                lineToRelative(7.46f, -30.15f)
                lineTo(133.45f, 164.7f)
                arcToRelative(4f, 4f, 0f, false, true, 2.24f, -7.08f)
                lineToRelative(32.24f, -2.49f)
                lineToRelative(12.4f, -28.72f)
                arcToRelative(4f, 4f, 0f, false, true, 7.34f, 0f)
                lineToRelative(12.4f, 28.72f)
                lineToRelative(32.24f, 2.49f)
                arcToRelative(4f, 4f, 0f, false, true, 2.24f, 7.08f)
                close()
                moveToRelative(-12.74f, 0.14f)
                lineTo(197f, 162.92f)
                arcToRelative(4f, 4f, 0f, false, true, -3.36f, -2.4f)
                lineTo(184f, 138.1f)
                lineToRelative(-9.68f, 22.42f)
                arcToRelative(4f, 4f, 0f, false, true, -3.36f, 2.4f)
                lineToRelative(-24.77f, 1.92f)
                lineTo(165f, 180.32f)
                arcToRelative(4f, 4f, 0f, false, true, 1.33f, 4.05f)
                lineToRelative(-5.78f, 23.36f)
                lineTo(182f, 195.09f)
                arcToRelative(4f, 4f, 0f, false, true, 4.06f, 0f)
                lineToRelative(21.47f, 12.64f)
                lineToRelative(-5.78f, -23.36f)
                arcToRelative(4f, 4f, 0f, false, true, 1.33f, -4.05f)
                close()
            }
        }.build()
        return _FolderSimpleStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleStar: ImageVector? = null
