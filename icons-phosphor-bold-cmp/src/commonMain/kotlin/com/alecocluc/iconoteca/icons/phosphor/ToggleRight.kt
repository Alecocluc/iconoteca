package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ToggleRight: ImageVector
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
                moveTo(176f, 52f)
                horizontalLineTo(80f)
                arcToRelative(76f, 76f, 0f, false, false, 0f, 152f)
                horizontalLineToRelative(96f)
                arcToRelative(76f, 76f, 0f, false, false, 0f, -152f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(80f)
                arcTo(52f, 52f, 0f, false, true, 80f, 76f)
                horizontalLineToRelative(96f)
                arcToRelative(52f, 52f, 0f, false, true, 0f, 104f)
                close()
                moveToRelative(0f, -88f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 176f, 92f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                close()
            }
        }.build()
        return _ToggleRight!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight: ImageVector? = null
