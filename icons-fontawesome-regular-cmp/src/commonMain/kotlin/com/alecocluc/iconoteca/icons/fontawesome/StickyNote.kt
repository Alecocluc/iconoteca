package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.StickyNote: ImageVector
    get() {
        if (_StickyNote != null) {
            return _StickyNote!!
        }
        _StickyNote = ImageVector.Builder(
            name = "StickyNote",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 432f)
                lineTo(64f, 432f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 96f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(320f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 176f)
                lineToRelative(-88f, 0f)
                curveToRelative(-39.8f, 0f, -72f, 32.2f, -72f, 72f)
                lineToRelative(0f, 88f)
                close()
                moveTo(380.1f, 320f)
                lineTo(288f, 412.1f)
                lineTo(288f, 344f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(68.1f, 0f)
                close()
                moveTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(197.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineTo(429.3f, 338.7f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                close()
            }
        }.build()
        return _StickyNote!!
    }

@Suppress("ObjectPropertyName")
private var _StickyNote: ImageVector? = null
