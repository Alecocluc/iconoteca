package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowWrap20: ImageVector
    get() {
        if (_ArrowWrap20 != null) {
            return _ArrowWrap20!!
        }
        _ArrowWrap20 = ImageVector.Builder(
            name = "ArrowWrap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                horizontalLineToRelative(9.19f)
                lineToRelative(-0.22f, -0.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.22f, -0.22f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -6.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _ArrowWrap20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrap20: ImageVector? = null
