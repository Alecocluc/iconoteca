package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimpleMinus: ImageVector
    get() {
        if (_FolderSimpleMinus != null) {
            return _FolderSimpleMinus!!
        }
        _FolderSimpleMinus = ImageVector.Builder(
            name = "FolderSimpleMinus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 132f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveTo(236f, 88f)
                verticalLineTo(200.89f)
                arcTo(19.13f, 19.13f, 0f, false, true, 216.89f, 220f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 40f, 44f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, 12f, 4f)
                lineTo(132f, 68f)
                horizontalLineToRelative(84f)
                arcTo(20f, 20f, 0f, false, true, 236f, 88f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(130.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, -12f, -4f)
                lineTo(92f, 68f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _FolderSimpleMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleMinus: ImageVector? = null
