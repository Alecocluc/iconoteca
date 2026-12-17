package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderDashed: ImageVector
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
            ) {
                moveTo(92f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(39.38f)
                arcTo(11.4f, 11.4f, 0f, false, true, 28f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8.62f)
                arcTo(3.39f, 3.39f, 0f, false, false, 39.38f, 204f)
                horizontalLineTo(88f)
                arcTo(4f, 4f, 0f, false, true, 92f, 208f)
                close()
                moveToRelative(68f, -4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(64f, -56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(48.89f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -3.11f, 3.11f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(16.89f)
                arcTo(11.12f, 11.12f, 0f, false, false, 228f, 200.89f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 224f, 148f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveTo(28f, 80f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(92.69f)
                arcToRelative(11.9f, 11.9f, 0f, false, true, 8.48f, 3.52f)
                lineToRelative(29.66f, 29.65f)
                arcTo(4f, 4f, 0f, false, true, 128f, 84f)
                horizontalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 28f, 80f)
                close()
                moveToRelative(8f, -4f)
                horizontalLineToRelative(82.34f)
                lineTo(95.51f, 53.17f)
                arcTo(4f, 4f, 0f, false, false, 92.69f, 52f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveToRelative(-4f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, false, 32f, 156f)
                close()
            }
        }.build()
        return _FolderDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDashed: ImageVector? = null
