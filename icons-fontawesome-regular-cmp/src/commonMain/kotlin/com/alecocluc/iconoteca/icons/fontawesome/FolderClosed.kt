package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FolderClosed: ImageVector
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
                moveTo(448f, 400f)
                lineTo(64f, 400f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -144f)
                lineToRelative(416f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                close()
                moveToRelative(16f, -208f)
                lineToRelative(-416f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(138.7f, 0f)
                curveToRelative(3.5f, 0f, 6.8f, 1.1f, 9.6f, 3.2f)
                lineTo(250.7f, 112f)
                curveToRelative(13.8f, 10.4f, 30.7f, 16f, 48f, 16f)
                lineTo(448f, 128f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                close()
                moveTo(64f, 448f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -240f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(298.7f, 80f)
                curveToRelative(-6.9f, 0f, -13.7f, -2.2f, -19.2f, -6.4f)
                lineTo(241.1f, 44.8f)
                curveTo(230f, 36.5f, 216.5f, 32f, 202.7f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                close()
            }
        }.build()
        return _FolderClosed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderClosed: ImageVector? = null
