package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalLeftRight16: ImageVector
    get() {
        if (_ArrowBidirectionalLeftRight16 != null) {
            return _ArrowBidirectionalLeftRight16!!
        }
        _ArrowBidirectionalLeftRight16 = ImageVector.Builder(
            name = "ArrowBidirectionalLeftRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.03f, 5.22f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(4.56f, 7.75f)
                horizontalLineToRelative(6.88f)
                lineTo(9.97f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.75f, 2.75f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.47f, -1.47f)
                horizontalLineTo(4.56f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(2.22f, 9.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.75f, -2.75f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowBidirectionalLeftRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalLeftRight16: ImageVector? = null
