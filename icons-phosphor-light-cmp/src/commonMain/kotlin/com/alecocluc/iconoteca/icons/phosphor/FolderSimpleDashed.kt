package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimpleDashed: ImageVector
    get() {
        if (_FolderSimpleDashed != null) {
            return _FolderSimpleDashed!!
        }
        _FolderSimpleDashed = ImageVector.Builder(
            name = "FolderSimpleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124.4f, 84.8f)
                lineTo(94.53f, 62.4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.2f, -0.4f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 40f, 50f)
                horizontalLineTo(93.33f)
                arcToRelative(14f, 14f, 0f, false, true, 8.4f, 2.8f)
                lineTo(131.6f, 75.2f)
                arcToRelative(6f, 6f, 0f, false, true, -7.2f, 9.6f)
                close()
                moveTo(88f, 202f)
                horizontalLineTo(39.38f)
                arcTo(1.4f, 1.4f, 0f, false, true, 38f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(8.62f)
                arcTo(13.39f, 13.39f, 0f, false, false, 39.38f, 214f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(72f, 0f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(64f, -56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(16.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 230f, 200.89f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 224f, 146f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(32f, 158f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 32f, 158f)
                close()
            }
        }.build()
        return _FolderSimpleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleDashed: ImageVector? = null
