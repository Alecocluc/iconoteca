package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderOpen: ImageVector
    get() {
        if (_FolderOpen != null) {
            return _FolderOpen!!
        }
        _FolderOpen = ImageVector.Builder(
            name = "FolderOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.23f, 112.31f)
                arcTo(20f, 20f, 0f, false, false, 232f, 104f)
                horizontalLineTo(220f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(132f)
                lineTo(105.34f, 48f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12f, -4f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(208f)
                horizontalLineToRelative(0f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(211.1f)
                arcToRelative(12f, 12f, 0f, false, false, 11.33f, -8f)
                lineToRelative(28.49f, -81.47f)
                lineToRelative(0.06f, -0.17f)
                arcTo(20f, 20f, 0f, false, false, 248.23f, 112.31f)
                close()
                moveTo(92f, 68f)
                lineToRelative(26.67f, 20f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, 4f)
                horizontalLineTo(196f)
                verticalLineToRelative(12f)
                horizontalLineTo(69.77f)
                arcToRelative(20f, 20f, 0f, false, false, -18.94f, 13.58f)
                lineTo(44f, 137.15f)
                verticalLineTo(68f)
                close()
                moveTo(202.59f, 196f)
                horizontalLineTo(48.89f)
                lineToRelative(23.72f, -68f)
                horizontalLineTo(226.37f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
