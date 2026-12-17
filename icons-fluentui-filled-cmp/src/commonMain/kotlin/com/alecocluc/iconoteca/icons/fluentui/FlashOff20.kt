package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashOff20: ImageVector
    get() {
        if (_FlashOff20 != null) {
            return _FlashOff20!!
        }
        _FlashOff20 = ImageVector.Builder(
            name = "FlashOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.86f, 12.56f)
                lineToRelative(5.29f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.12f, 3.13f)
                lineToRelative(-1.33f, 4.66f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(5f, -5.12f)
                close()
                moveToRelative(3.67f, -3.74f)
                lineToRelative(-2.27f, 2.32f)
                lineTo(5.9f, 3.78f)
                lineToRelative(0.29f, -1f)
                curveTo(6.32f, 2.3f, 6.74f, 2f, 7.21f, 2f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.73f, 0f, 1.24f, 0.71f, 1f, 1.4f)
                lineTo(12.2f, 7f)
                horizontalLineToRelative(2.57f)
                curveToRelative(0.94f, 0f, 1.4f, 1.14f, 0.76f, 1.81f)
                close()
            }
        }.build()
        return _FlashOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOff20: ImageVector? = null
