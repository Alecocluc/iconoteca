package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowWrap32: ImageVector
    get() {
        if (_ArrowWrap32 != null) {
            return _ArrowWrap32!!
        }
        _ArrowWrap32 = ImageVector.Builder(
            name = "ArrowWrap32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(19f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0f, 11.5f)
                horizontalLineTo(8.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                horizontalLineToRelative(16.98f)
                lineToRelative(-0.86f, -0.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(3f, 3f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-3f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(0.86f, -0.87f)
                horizontalLineTo(8.75f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0f, -11.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                horizontalLineToRelative(-19f)
                curveTo(3.56f, 8f, 3f, 7.44f, 3f, 6.75f)
                close()
            }
        }.build()
        return _ArrowWrap32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrap32: ImageVector? = null
