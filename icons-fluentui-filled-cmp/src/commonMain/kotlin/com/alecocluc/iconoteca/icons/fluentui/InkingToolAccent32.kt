package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingToolAccent32: ImageVector
    get() {
        if (_InkingToolAccent32 != null) {
            return _InkingToolAccent32!!
        }
        _InkingToolAccent32 = ImageVector.Builder(
            name = "InkingToolAccent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, 0.45f)
                lineToRelative(-5f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -1.8f, -0.9f)
                lineTo(20.89f, 9f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                close()
                moveToRelative(14.86f, 21.88f)
                curveToRelative(0f, 1.86f, -0.87f, 3.37f, -1.93f, 3.37f)
                curveToRelative(-1.07f, 0f, -1.93f, -1.51f, -1.93f, -3.38f)
                curveToRelative(0f, -1.86f, 0.86f, -3.37f, 1.93f, -3.37f)
                curveToRelative(1.06f, 0f, 1.93f, 1.51f, 1.93f, 3.38f)
                close()
            }
        }.build()
        return _InkingToolAccent32!!
    }

@Suppress("ObjectPropertyName")
private var _InkingToolAccent32: ImageVector? = null
