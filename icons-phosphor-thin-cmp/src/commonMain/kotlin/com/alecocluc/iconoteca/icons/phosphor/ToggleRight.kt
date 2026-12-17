package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ToggleRight: ImageVector
    get() {
        if (_ToggleRight != null) {
            return _ToggleRight!!
        }
        _ToggleRight = ImageVector.Builder(
            name = "ToggleRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 60f)
                horizontalLineTo(80f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, 136f)
                horizontalLineToRelative(96f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, -136f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(80f)
                arcTo(60f, 60f, 0f, false, true, 80f, 68f)
                horizontalLineToRelative(96f)
                arcToRelative(60f, 60f, 0f, false, true, 0f, 120f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 176f, 92f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 176f, 156f)
                close()
            }
        }.build()
        return _ToggleRight!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight: ImageVector? = null
