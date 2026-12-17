package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimple: ImageVector
    get() {
        if (_FolderSimple != null) {
            return _FolderSimple!!
        }
        _FolderSimple = ImageVector.Builder(
            name = "FolderSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 68f)
                horizontalLineTo(132f)
                lineTo(105.33f, 48f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12f, -4f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 236f, 200.89f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveToRelative(-4f, 128f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                lineToRelative(26.67f, 20f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, 4f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _FolderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimple: ImageVector? = null
