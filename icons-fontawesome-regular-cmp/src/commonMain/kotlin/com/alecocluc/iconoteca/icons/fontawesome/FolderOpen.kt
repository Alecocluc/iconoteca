package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FolderOpen: ImageVector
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
                moveTo(97.5f, 400f)
                lineToRelative(50f, -160f)
                lineToRelative(379.4f, 0f)
                lineToRelative(-50f, 160f)
                lineToRelative(-379.4f, 0f)
                close()
                moveToRelative(190.7f, 48f)
                lineTo(477f, 448f)
                curveToRelative(21f, 0f, 39.6f, -13.6f, 45.8f, -33.7f)
                lineToRelative(50f, -160f)
                curveToRelative(9.7f, -30.9f, -13.4f, -62.3f, -45.8f, -62.3f)
                lineToRelative(-379.4f, 0f)
                curveToRelative(-21f, 0f, -39.6f, 13.6f, -45.8f, 33.7f)
                lineTo(80.2f, 294.4f)
                lineTo(80.2f, 96f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(138.7f, 0f)
                curveToRelative(3.5f, 0f, 6.8f, 1.1f, 9.6f, 3.2f)
                lineTo(282.9f, 112f)
                curveToRelative(13.8f, 10.4f, 30.7f, 16f, 48f, 16f)
                lineToRelative(117.3f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(48f, 0f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(330.9f, 80f)
                curveToRelative(-6.9f, 0f, -13.7f, -2.2f, -19.2f, -6.4f)
                lineTo(273.3f, 44.8f)
                curveTo(262.2f, 36.5f, 248.8f, 32f, 234.9f, 32f)
                lineTo(96.2f, 32f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
