package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceMehBlank: ImageVector
    get() {
        if (_FaceMehBlank != null) {
            return _FaceMehBlank!!
        }
        _FaceMehBlank = ImageVector.Builder(
            name = "FaceMehBlank",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, -416f)
                close()
                moveTo(512f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                close()
                moveTo(144f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(192f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FaceMehBlank!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMehBlank: ImageVector? = null
