package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FolderBlank: ImageVector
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
        return _FolderBlank!!
    }

@Suppress("ObjectPropertyName")
private var _FolderBlank: ImageVector? = null
