package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandPoint32: ImageVector
    get() {
        if (_HandPoint32 != null) {
            return _HandPoint32!!
        }
        _HandPoint32 = ImageVector.Builder(
            name = "HandPoint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                verticalLineToRelative(5.54f)
                lineToRelative(4.06f, 0.63f)
                arcToRelative(7f, 7f, 0f, false, true, 5.73f, 8.63f)
                lineToRelative(-1.51f, 5.96f)
                arcTo(4f, 4f, 0f, false, true, 24f, 29.24f)
                lineToRelative(-4.73f, 0.71f)
                curveToRelative(-2.09f, 0.32f, -3.83f, -1.05f, -4.65f, -2.69f)
                curveToRelative(-1.13f, -2.27f, -3.83f, -5.33f, -11.7f, -8.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -2.23f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, 8.36f, -2.4f)
                lineToRelative(1.37f, 0.58f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _HandPoint32!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint32: ImageVector? = null
