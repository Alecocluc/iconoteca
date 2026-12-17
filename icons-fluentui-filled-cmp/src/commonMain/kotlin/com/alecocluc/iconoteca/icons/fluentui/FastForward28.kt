package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FastForward28: ImageVector
    get() {
        if (_FastForward28 != null) {
            return _FastForward28!!
        }
        _FastForward28 = ImageVector.Builder(
            name = "FastForward28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.64f, 4.86f)
                arcTo(1.63f, 1.63f, 0f, false, false, 13f, 6.13f)
                verticalLineToRelative(4.57f)
                lineTo(5.64f, 4.86f)
                arcTo(1.62f, 1.62f, 0f, false, false, 3f, 6.13f)
                verticalLineToRelative(15.74f)
                arcToRelative(1.62f, 1.62f, 0f, false, false, 2.64f, 1.27f)
                lineTo(13f, 17.3f)
                verticalLineToRelative(4.57f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, 2.64f, 1.27f)
                lineToRelative(9.63f, -7.64f)
                curveToRelative(0.97f, -0.77f, 0.97f, -2.23f, 0f, -3f)
                lineToRelative(-9.63f, -7.64f)
                close()
            }
        }.build()
        return _FastForward28!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward28: ImageVector? = null
