package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowWrapUpToDown20: ImageVector
    get() {
        if (_ArrowWrapUpToDown20 != null) {
            return _ArrowWrapUpToDown20!!
        }
        _ArrowWrapUpToDown20 = ImageVector.Builder(
            name = "ArrowWrapUpToDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.5f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(9.19f)
                lineToRelative(-0.22f, -0.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-0.22f, 0.22f)
                verticalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -6.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                verticalLineToRelative(-10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _ArrowWrapUpToDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapUpToDown20: ImageVector? = null
