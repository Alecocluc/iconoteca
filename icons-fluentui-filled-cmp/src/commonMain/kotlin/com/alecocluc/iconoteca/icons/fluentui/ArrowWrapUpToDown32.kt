package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowWrapUpToDown32: ImageVector
    get() {
        if (_ArrowWrapUpToDown32 != null) {
            return _ArrowWrapUpToDown32!!
        }
        _ArrowWrapUpToDown32 = ImageVector.Builder(
            name = "ArrowWrapUpToDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(19f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 11.5f, 0f)
                verticalLineTo(8.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.5f, 0f)
                verticalLineToRelative(16.98f)
                lineToRelative(-0.87f, -0.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(3f, 3f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-0.87f, 0.86f)
                verticalLineTo(8.75f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -11.5f, 0f)
                verticalLineToRelative(14.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                verticalLineToRelative(-19f)
                curveTo(8f, 3.56f, 7.44f, 3f, 6.75f, 3f)
                close()
            }
        }.build()
        return _ArrowWrapUpToDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapUpToDown32: ImageVector? = null
