package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoEdit20: ImageVector
    get() {
        if (_LayoutColumnTwoEdit20 != null) {
            return _LayoutColumnTwoEdit20!!
        }
        _LayoutColumnTwoEdit20 = ImageVector.Builder(
            name = "LayoutColumnTwoEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.81f, 10.55f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.03f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(9.5f, 15.92f)
                lineToRelative(-0.07f, 0.24f)
                lineToRelative(-0.2f, 0.84f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(12.92f)
                close()
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                curveToRelative(-0.69f, 0.04f, -1.37f, 0.31f, -1.9f, 0.84f)
                lineToRelative(-4.6f, 4.6f)
                verticalLineTo(3f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _LayoutColumnTwoEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoEdit20: ImageVector? = null
