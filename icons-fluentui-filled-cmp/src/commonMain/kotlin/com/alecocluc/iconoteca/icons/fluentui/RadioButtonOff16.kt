package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RadioButtonOff16: ImageVector
    get() {
        if (_RadioButtonOff16 != null) {
            return _RadioButtonOff16!!
        }
        _RadioButtonOff16 = ImageVector.Builder(
            name = "RadioButtonOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.15f, 14.85f)
                curveToRelative(0.1f, 0.1f, 0.22f, 0.15f, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.28f, 2.28f)
                arcToRelative(6f, 6f, 0f, false, false, 8.44f, 8.44f)
                lineToRelative(2.28f, 2.28f)
                close()
                moveToRelative(-2.99f, -2.98f)
                arcToRelative(5f, 5f, 0f, false, true, -7.03f, -7.03f)
                lineToRelative(1.43f, 1.42f)
                arcToRelative(3f, 3f, 0f, false, false, 4.18f, 4.18f)
                lineToRelative(1.42f, 1.43f)
                close()
                moveTo(4.95f, 2.83f)
                arcToRelative(6f, 6f, 0f, false, true, 8.22f, 8.22f)
                lineToRelative(-0.74f, -0.74f)
                arcToRelative(5f, 5f, 0f, false, false, -6.74f, -6.74f)
                lineToRelative(-0.74f, -0.74f)
                close()
                moveToRelative(5.94f, 5.94f)
                arcToRelative(3f, 3f, 0f, false, false, -3.66f, -3.66f)
                lineToRelative(3.66f, 3.66f)
                close()
            }
        }.build()
        return _RadioButtonOff16!!
    }

@Suppress("ObjectPropertyName")
private var _RadioButtonOff16: ImageVector? = null
