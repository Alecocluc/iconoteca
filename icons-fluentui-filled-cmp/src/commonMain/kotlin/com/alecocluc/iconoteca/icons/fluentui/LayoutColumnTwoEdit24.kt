package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoEdit24: ImageVector
    get() {
        if (_LayoutColumnTwoEdit24 != null) {
            return _LayoutColumnTwoEdit24!!
        }
        _LayoutColumnTwoEdit24 = ImageVector.Builder(
            name = "LayoutColumnTwoEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.1f, 12.67f)
                arcToRelative(2.29f, 2.29f, 0f, false, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                lineToRelative(5.91f, -5.9f)
                close()
                moveToRelative(-7.85f, 8f)
                lineToRelative(-0.08f, 0.33f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(17.66f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(4.76f)
                curveToRelative(-0.93f, -0.08f, -1.9f, 0.24f, -2.6f, 0.95f)
                lineToRelative(-5.65f, 5.65f)
                verticalLineTo(3f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _LayoutColumnTwoEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoEdit24: ImageVector? = null
