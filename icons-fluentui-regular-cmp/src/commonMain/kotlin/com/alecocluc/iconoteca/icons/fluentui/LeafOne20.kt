package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafOne20: ImageVector
    get() {
        if (_LeafOne20 != null) {
            return _LeafOne20!!
        }
        _LeafOne20 = ImageVector.Builder(
            name = "LeafOne20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.07f, 2.46f)
                lineToRelative(3.24f, 3.3f)
                arcTo(6.03f, 6.03f, 0f, false, true, 10.5f, 16f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(16f)
                arcTo(6.03f, 6.03f, 0f, false, true, 5.69f, 5.76f)
                lineToRelative(3.24f, -3.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.14f, 0f)
                close()
                moveToRelative(-0.57f, 12.53f)
                arcToRelative(5.03f, 5.03f, 0f, false, false, 3.1f, -8.52f)
                lineToRelative(-3.24f, -3.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0f)
                lineTo(6.4f, 6.46f)
                arcTo(5.03f, 5.03f, 0f, false, false, 9.5f, 15f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _LeafOne20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne20: ImageVector? = null
