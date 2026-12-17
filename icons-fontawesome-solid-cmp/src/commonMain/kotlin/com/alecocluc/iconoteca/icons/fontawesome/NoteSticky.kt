package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NoteSticky: ImageVector
    get() {
        if (_NoteSticky != null) {
            return _NoteSticky!!
        }
        _NoteSticky = ImageVector.Builder(
            name = "NoteSticky",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 213.5f)
                curveToRelative(0f, 17f, -6.7f, 33.3f, -18.7f, 45.3f)
                lineTo(322.7f, 461.3f)
                curveToRelative(-12f, 12f, -28.3f, 18.7f, -45.3f, 18.7f)
                lineTo(64f, 480f)
                close()
                moveTo(389.5f, 304f)
                lineTo(296f, 304f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 93.5f)
                lineToRelative(117.5f, -117.5f)
                close()
            }
        }.build()
        return _NoteSticky!!
    }

@Suppress("ObjectPropertyName")
private var _NoteSticky: ImageVector? = null
