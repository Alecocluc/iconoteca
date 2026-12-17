package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FolderOpen: ImageVector
    get() {
        if (_FolderOpen != null) {
            return _FolderOpen!!
        }
        _FolderOpen = ImageVector.Builder(
            name = "FolderOpen",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 225.6f)
                lineTo(32.4f, 296.2f)
                lineTo(32.4f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(138.7f, 0f)
                curveToRelative(13.8f, 0f, 27.3f, 4.5f, 38.4f, 12.8f)
                lineToRelative(38.4f, 28.8f)
                curveToRelative(5.5f, 4.2f, 12.3f, 6.4f, 19.2f, 6.4f)
                lineToRelative(117.3f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 16f)
                lineToRelative(-365.4f, 0f)
                curveToRelative(-41.3f, 0f, -78f, 26.4f, -91.1f, 65.6f)
                close()
                moveTo(477.8f, 448f)
                lineTo(99f, 448f)
                curveToRelative(-32.8f, 0f, -55.9f, -32.1f, -45.5f, -63.2f)
                lineToRelative(48f, -144f)
                curveTo(108f, 221.2f, 126.4f, 208f, 147f, 208f)
                lineToRelative(378.8f, 0f)
                curveToRelative(32.8f, 0f, 55.9f, 32.1f, 45.5f, 63.2f)
                lineToRelative(-48f, 144f)
                curveToRelative(-6.5f, 19.6f, -24.9f, 32.8f, -45.5f, 32.8f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
