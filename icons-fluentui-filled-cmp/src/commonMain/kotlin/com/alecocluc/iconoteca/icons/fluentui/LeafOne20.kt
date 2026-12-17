package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafOne20: ImageVector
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
                moveTo(11.07f, 2.46f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.14f, 0f)
                lineToRelative(-3.24f, 3.3f)
                arcToRelative(6.03f, 6.03f, 0f, false, false, 0.06f, 8.5f)
                verticalLineToRelative(0.01f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, 3.75f, 1.74f)
                verticalLineToRelative(1.49f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(16f)
                curveToRelative(1.36f, -0.1f, 2.7f, -0.68f, 3.74f, -1.73f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.01f, -0.02f)
                arcToRelative(6.03f, 6.03f, 0f, false, false, 0.05f, -8.48f)
                lineToRelative(-3.24f, -3.3f)
                close()
                moveTo(10.5f, 15f)
                curveToRelative(-0.33f, 0.03f, -0.67f, 0.03f, -1f, 0f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _LeafOne20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne20: ImageVector? = null
