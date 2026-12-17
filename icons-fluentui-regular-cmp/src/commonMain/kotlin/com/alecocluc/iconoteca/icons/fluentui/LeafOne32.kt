package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafOne32: ImageVector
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
                moveTo(17.95f, 3.8f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -3.9f, 0f)
                lineTo(8.93f, 8.94f)
                arcTo(10f, 10f, 0f, false, false, 15f, 25.95f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3.05f)
                arcToRelative(10f, 10f, 0f, false, false, 6.07f, -17.02f)
                lineTo(17.95f, 3.8f)
                close()
                moveTo(17f, 23.95f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(8.94f)
                arcToRelative(8f, 8f, 0f, false, true, -4.66f, -13.6f)
                lineToRelative(5.12f, -5.12f)
                curveToRelative(0.3f, -0.3f, 0.78f, -0.3f, 1.08f, 0f)
                lineToRelative(5.12f, 5.12f)
                arcTo(8f, 8f, 0f, false, true, 17f, 23.94f)
                close()
            }
        }.build()
        return _LeafOne32!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne32: ImageVector? = null
