package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRight28: ImageVector
    get() {
        if (_ArrowUpRight28 != null) {
            return _ArrowUpRight28!!
        }
        _ArrowUpRight28 = ImageVector.Builder(
            name = "ArrowUpRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.22f, 24.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineTo(22.44f, 4.5f)
                horizontalLineToRelative(-9.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.56f)
                lineTo(4.28f, 24.78f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight28: ImageVector? = null
