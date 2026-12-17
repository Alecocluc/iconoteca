package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward20: ImageVector
    get() {
        if (_ArrowForward20 != null) {
            return _ArrowForward20!!
        }
        _ArrowForward20 = ImageVector.Builder(
            name = "ArrowForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.22f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.22f, -3.22f)
                horizontalLineTo(9.25f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveTo(2f, 11.25f, 5.25f, 8f, 9.25f, 8f)
                horizontalLineToRelative(6.19f)
                lineToRelative(-3.22f, -3.22f)
                close()
            }
        }.build()
        return _ArrowForward20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward20: ImageVector? = null
