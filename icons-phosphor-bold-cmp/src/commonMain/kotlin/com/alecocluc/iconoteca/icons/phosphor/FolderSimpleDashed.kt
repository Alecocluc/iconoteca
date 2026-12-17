package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimpleDashed: ImageVector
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
                moveTo(20f, 80f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 40f, 44f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, 12f, 4f)
                lineTo(135.2f, 70.4f)
                arcToRelative(12f, 12f, 0f, true, true, -14.4f, 19.2f)
                lineTo(92f, 68f)
                horizontalLineTo(44f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(88f, 196f)
                horizontalLineTo(44f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(8.62f)
                arcTo(19.41f, 19.41f, 0f, false, false, 39.38f, 220f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(72f, 0f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(64f, -56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(44f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(16.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 236f, 200.89f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 224f, 140f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveTo(32f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, false, 32f, 164f)
                close()
            }
        }.build()
        return _FolderSimpleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleDashed: ImageVector? = null
