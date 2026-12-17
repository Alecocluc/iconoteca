package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pin32: ImageVector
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
                moveTo(15.74f, 4.28f)
                arcToRelative(4f, 4f, 0f, false, true, 6.41f, -1.04f)
                lineToRelative(6.61f, 6.61f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 6.4f)
                lineToRelative(-6.35f, 3.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.75f, 0.87f)
                lineToRelative(-1.66f, 4.98f)
                arcToRelative(2f, 2f, 0f, false, true, -3.31f, 0.78f)
                lineToRelative(-4.15f, -4.15f)
                lineToRelative(-6.09f, 6.1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1.42f)
                lineToRelative(6.09f, -6.09f)
                lineToRelative(-4.15f, -4.15f)
                arcToRelative(2f, 2f, 0f, false, true, 0.78f, -3.31f)
                lineToRelative(4.98f, -1.66f)
                curveToRelative(0.38f, -0.13f, 0.7f, -0.4f, 0.87f, -0.75f)
                lineToRelative(3.17f, -6.35f)
                close()
            }
        }.build()
        return _Pin32!!
    }

@Suppress("ObjectPropertyName")
private var _Pin32: ImageVector? = null
