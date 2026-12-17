package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonOff32: ImageVector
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
                lineTo(2.29f, 3.71f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.42f)
                lineTo(22f, 23.4f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.51f, 0.86f)
                lineTo(16f, 27.16f)
                lineToRelative(-4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, true, 10f, 29f)
                verticalLineToRelative(-9f)
                arcTo(9.98f, 9.98f, 0f, false, true, 6.76f, 8.17f)
                close()
                moveToRelative(13.07f, 13.07f)
                arcToRelative(9.97f, 9.97f, 0f, false, true, -7.83f, -0.07f)
                verticalLineToRelative(6.06f)
                lineToRelative(3.49f, -2.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.02f, 0f)
                lineToRelative(3.49f, 2.1f)
                verticalLineTo(21.4f)
                lineToRelative(-0.17f, -0.17f)
                close()
                moveToRelative(-1.57f, -1.56f)
                lineTo(8.32f, 9.74f)
                arcToRelative(8f, 8f, 0f, false, false, 9.94f, 9.94f)
                close()
                moveTo(24f, 12f)
                curveToRelative(0f, 2.33f, -1f, 4.42f, -2.58f, 5.88f)
                lineToRelative(1.41f, 1.42f)
                arcTo(10f, 10f, 0f, true, false, 8.7f, 5.17f)
                lineToRelative(1.41f, 1.41f)
                arcTo(8f, 8f, 0f, false, true, 24f, 12f)
                close()
            }
        }.build()
        return _RibbonOff32!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff32: ImageVector? = null
