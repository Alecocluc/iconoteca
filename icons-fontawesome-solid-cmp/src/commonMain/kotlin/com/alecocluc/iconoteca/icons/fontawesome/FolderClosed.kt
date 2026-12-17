package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FolderClosed: ImageVector
    get() {
        if (_FolderClosed != null) {
            return _FolderClosed!!
        }
        _FolderClosed = ImageVector.Builder(
            name = "FolderClosed",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 448f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(512f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                close()
                moveToRelative(64f, -288f)
                lineTo(0f, 160f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(138.7f, 0f)
                curveToRelative(13.8f, 0f, 27.3f, 4.5f, 38.4f, 12.8f)
                lineToRelative(38.4f, 28.8f)
                curveToRelative(5.5f, 4.2f, 12.3f, 6.4f, 19.2f, 6.4f)
                lineTo(448f, 80f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 16f)
                close()
            }
        }.build()
        return _FolderClosed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderClosed: ImageVector? = null
