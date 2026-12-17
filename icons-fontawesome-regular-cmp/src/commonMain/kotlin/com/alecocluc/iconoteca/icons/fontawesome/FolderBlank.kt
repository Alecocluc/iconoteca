package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FolderBlank: ImageVector
    get() {
        if (_FolderBlank != null) {
            return _FolderBlank!!
        }
        _FolderBlank = ImageVector.Builder(
            name = "FolderBlank",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 400f)
                lineToRelative(384f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -240f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-149.3f, 0f)
                curveToRelative(-17.3f, 0f, -34.2f, -5.6f, -48f, -16f)
                lineTo(212.3f, 83.2f)
                curveToRelative(-2.8f, -2.1f, -6.1f, -3.2f, -9.6f, -3.2f)
                lineTo(64f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                close()
                moveToRelative(384f, 48f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(138.7f, 0f)
                curveToRelative(13.8f, 0f, 27.3f, 4.5f, 38.4f, 12.8f)
                lineToRelative(38.4f, 28.8f)
                curveToRelative(5.5f, 4.2f, 12.3f, 6.4f, 19.2f, 6.4f)
                lineTo(448f, 80f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                close()
            }
        }.build()
        return _FolderBlank!!
    }

@Suppress("ObjectPropertyName")
private var _FolderBlank: ImageVector? = null
