package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin32: ImageVector
    get() {
        if (_Pin32 != null) {
            return _Pin32!!
        }
        _Pin32 = ImageVector.Builder(
            name = "Pin32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.15f, 3.24f)
                arcToRelative(4f, 4f, 0f, false, false, -6.4f, 1.04f)
                lineToRelative(-3.18f, 6.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.87f, 0.75f)
                lineToRelative(-4.98f, 1.66f)
                arcToRelative(2f, 2f, 0f, false, false, -0.78f, 3.31f)
                lineToRelative(4.15f, 4.15f)
                lineTo(4f, 26.6f)
                verticalLineTo(28f)
                horizontalLineToRelative(1.41f)
                lineToRelative(6.09f, -6.09f)
                lineToRelative(4.15f, 4.15f)
                arcToRelative(2f, 2f, 0f, false, false, 3.31f, -0.78f)
                lineToRelative(1.66f, -4.98f)
                curveToRelative(0.13f, -0.38f, 0.4f, -0.69f, 0.75f, -0.87f)
                lineToRelative(6.35f, -3.17f)
                arcToRelative(4f, 4f, 0f, false, false, 1.04f, -6.41f)
                lineToRelative(-6.61f, -6.61f)
                close()
                moveToRelative(-4.62f, 1.93f)
                arcToRelative(2f, 2f, 0f, false, true, 3.2f, -0.52f)
                lineToRelative(6.62f, 6.61f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 3.2f)
                lineToRelative(-6.35f, 3.18f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.76f, 2.03f)
                lineToRelative(-1.66f, 4.98f)
                lineToRelative(-9.7f, -9.71f)
                lineToRelative(4.97f, -1.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.03f, -1.76f)
                lineToRelative(3.17f, -6.35f)
                close()
            }
        }.build()
        return _Pin32!!
    }

@Suppress("ObjectPropertyName")
private var _Pin32: ImageVector? = null
