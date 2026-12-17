package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalLeftRight20: ImageVector
    get() {
        if (_ArrowBidirectionalLeftRight20 != null) {
            return _ArrowBidirectionalLeftRight20!!
        }
        _ArrowBidirectionalLeftRight20 = ImageVector.Builder(
            name = "ArrowBidirectionalLeftRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.78f, 5.72f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(5.56f, 9f)
                horizontalLineToRelative(8.88f)
                lineToRelative(-2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.22f, -2.22f)
                horizontalLineTo(5.56f)
                lineToRelative(2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowBidirectionalLeftRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalLeftRight20: ImageVector? = null
