package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonOff32: ImageVector
    get() {
        if (_RibbonOff32 != null) {
            return _RibbonOff32!!
        }
        _RibbonOff32 = ImageVector.Builder(
            name = "RibbonOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.76f, 8.17f)
                arcTo(9.97f, 9.97f, 0f, false, false, 10f, 20f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 9.83f, 1.24f)
                lineToRelative(1.13f, 1.14f)
                arcTo(11.45f, 11.45f, 0f, false, true, 10f, 21.8f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.51f, 0.86f)
                lineToRelative(4.49f, -2.7f)
                lineToRelative(4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, false, 22f, 29f)
                verticalLineToRelative(-5.59f)
                lineToRelative(6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4.46f, 4.46f)
                close()
                moveToRelative(1.94f, -3f)
                lineTo(22.83f, 19.3f)
                arcTo(10f, 10f, 0f, true, false, 8.7f, 5.17f)
                close()
            }
        }.build()
        return _RibbonOff32!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff32: ImageVector? = null
