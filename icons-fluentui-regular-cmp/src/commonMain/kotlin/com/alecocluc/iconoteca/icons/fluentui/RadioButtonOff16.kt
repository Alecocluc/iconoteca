package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RadioButtonOff16: ImageVector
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
                moveToRelative(1.85f, 1.15f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2.28f, -2.27f)
                arcToRelative(6f, 6f, 0f, false, true, -8.46f, -8.46f)
                lineTo(1.16f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                curveToRelative(1.2f, 0f, 2.3f, -0.42f, 3.16f, -1.13f)
                lineTo(4.13f, 4.84f)
                arcTo(4.98f, 4.98f, 0f, false, false, 3f, 8f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                curveToRelative(-0.83f, 0f, -1.6f, 0.22f, -2.3f, 0.58f)
                lineToRelative(-0.74f, -0.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.2f, 8.2f)
                lineToRelative(-0.74f, -0.73f)
                curveToRelative(0.36f, -0.7f, 0.58f, -1.47f, 0.58f, -2.3f)
                close()
            }
        }.build()
        return _RadioButtonOff16!!
    }

@Suppress("ObjectPropertyName")
private var _RadioButtonOff16: ImageVector? = null
