package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RecordVinyl: ImageVector
    get() {
        if (_RecordVinyl != null) {
            return _RecordVinyl!!
        }
        _RecordVinyl = ImageVector.Builder(
            name = "RecordVinyl",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(256f, -96f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
                moveToRelative(0f, 240f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _RecordVinyl!!
    }

@Suppress("ObjectPropertyName")
private var _RecordVinyl: ImageVector? = null
