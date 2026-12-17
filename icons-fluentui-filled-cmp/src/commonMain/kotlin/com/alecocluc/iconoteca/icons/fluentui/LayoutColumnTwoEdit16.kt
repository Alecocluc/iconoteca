package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoEdit16: ImageVector
    get() {
        if (_LayoutColumnTwoEdit16 != null) {
            return _LayoutColumnTwoEdit16!!
        }
        _LayoutColumnTwoEdit16 = ImageVector.Builder(
            name = "LayoutColumnTwoEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.81f, 6.55f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 2.64f, 2.64f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.03f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(7.5f, 9.45f)
                lineToRelative(-1.23f, 1.22f)
                curveToRelative(-0.4f, 0.41f, -0.7f, 0.92f, -0.84f, 1.49f)
                lineToRelative(-0.37f, 1.5f)
                curveToRelative(-0.03f, 0.11f, -0.05f, 0.23f, -0.06f, 0.34f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7.44f)
                close()
                moveToRelative(4f, -7.45f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(0.64f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -2.9f, 0.7f)
                lineToRelative(-2.6f, 2.6f)
                verticalLineTo(2f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _LayoutColumnTwoEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoEdit16: ImageVector? = null
