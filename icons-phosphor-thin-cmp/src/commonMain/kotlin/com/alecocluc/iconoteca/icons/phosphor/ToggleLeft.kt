package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ToggleLeft: ImageVector
    get() {
        if (_ToggleLeft != null) {
            return _ToggleLeft!!
        }
        _ToggleLeft = ImageVector.Builder(
            name = "ToggleLeft",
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
                moveTo(80f, 92f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 80f, 92f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 80f, 156f)
                close()
            }
        }.build()
        return _ToggleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleLeft: ImageVector? = null
