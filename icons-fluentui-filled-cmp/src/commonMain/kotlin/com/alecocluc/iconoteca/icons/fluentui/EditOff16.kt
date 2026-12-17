package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditOff16: ImageVector
    get() {
        if (_EditOff16 != null) {
            return _EditOff16!!
        }
        _EditOff16 = ImageVector.Builder(
            name = "EditOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.5f, 10.2f)
                lineToRelative(4.65f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.79f, 6.5f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.51f, -0.14f, 0.98f, -0.4f, 1.35f, -0.78f)
                lineToRelative(3.14f, -3.13f)
                close()
                moveToRelative(3.25f, -3.24f)
                lineToRelative(-1.84f, 1.83f)
                lineToRelative(-3.7f, -3.7f)
                lineToRelative(1.83f, -1.84f)
                lineToRelative(3.71f, 3.7f)
                close()
                moveToRelative(-2.22f, -5.2f)
                arcToRelative(2.62f, 2.62f, 0f, true, true, 3.7f, 3.71f)
                lineToRelative(-0.77f, 0.78f)
                lineToRelative(-3.71f, -3.7f)
                lineToRelative(0.78f, -0.79f)
                close()
            }
        }.build()
        return _EditOff16!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff16: ImageVector? = null
