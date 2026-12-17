package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ToggleLeft: ImageVector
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
                moveTo(176f, 58f)
                horizontalLineTo(80f)
                arcToRelative(70f, 70f, 0f, false, false, 0f, 140f)
                horizontalLineToRelative(96f)
                arcToRelative(70f, 70f, 0f, false, false, 0f, -140f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(80f)
                arcTo(58f, 58f, 0f, false, true, 80f, 70f)
                horizontalLineToRelative(96f)
                arcToRelative(58f, 58f, 0f, false, true, 0f, 116f)
                close()
                moveTo(80f, 90f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 80f, 90f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 80f, 154f)
                close()
            }
        }.build()
        return _ToggleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleLeft: ImageVector? = null
