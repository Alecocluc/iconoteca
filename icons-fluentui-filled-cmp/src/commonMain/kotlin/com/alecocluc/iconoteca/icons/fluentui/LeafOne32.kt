package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafOne32: ImageVector
    get() {
        if (_LeafOne32 != null) {
            return _LeafOne32!!
        }
        _LeafOne32 = ImageVector.Builder(
            name = "LeafOne32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.05f, 3.8f)
                arcToRelative(2.76f, 2.76f, 0f, false, true, 3.9f, 0f)
                lineToRelative(5.12f, 5.13f)
                arcTo(10f, 10f, 0f, false, true, 17f, 25.95f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.05f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, -9f, -9.99f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, 2.93f, -7.03f)
                lineToRelative(5.12f, -5.12f)
                close()
                moveTo(15f, 23.95f)
                curveToRelative(0.66f, 0.08f, 1.34f, 0.08f, 2f, 0f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8.94f)
                close()
            }
        }.build()
        return _LeafOne32!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne32: ImageVector? = null
