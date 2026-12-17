package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderDashed: ImageVector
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
                moveTo(100f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(39.38f)
                arcTo(19.41f, 19.41f, 0f, false, true, 20f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 100f, 208f)
                close()
                moveToRelative(60f, -12f)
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
                moveTo(20f, 80f)
                verticalLineTo(52f)
                arcTo(20f, 20f, 0f, false, true, 40f, 32f)
                horizontalLineTo(92.41f)
                arcToRelative(20f, 20f, 0f, false, true, 14.94f, 6.71f)
                horizontalLineToRelative(0f)
                lineTo(137f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -9f, 20f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, true, 20f, 80f)
                close()
                moveTo(44f, 68f)
                horizontalLineToRelative(57.28f)
                lineTo(90.61f, 56f)
                horizontalLineTo(44f)
                close()
            }
        }.build()
        return _FolderDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDashed: ImageVector? = null
