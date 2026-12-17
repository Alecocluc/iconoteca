package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimpleDashed: ImageVector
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
                moveTo(125.6f, 83.2f)
                lineTo(95.73f, 60.8f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, -0.8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(93.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 7.2f, 2.4f)
                lineTo(130.4f, 76.8f)
                arcToRelative(4f, 4f, 0f, true, true, -4.8f, 6.4f)
                close()
                moveTo(88f, 204f)
                horizontalLineTo(39.38f)
                arcTo(3.39f, 3.39f, 0f, false, true, 36f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(8.62f)
                arcTo(11.4f, 11.4f, 0f, false, false, 39.38f, 212f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(72f, 0f)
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
                moveTo(32f, 156f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, false, 32f, 156f)
                close()
            }
        }.build()
        return _FolderSimpleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleDashed: ImageVector? = null
