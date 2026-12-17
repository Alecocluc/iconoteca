package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalLeftRight28: ImageVector
    get() {
        if (_ArrowBidirectionalLeftRight28 != null) {
            return _ArrowBidirectionalLeftRight28!!
        }
        _ArrowBidirectionalLeftRight28 = ImageVector.Builder(
            name = "ArrowBidirectionalLeftRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(6.42f, 13f)
                horizontalLineTo(21.6f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(4.3f, -4.3f)
                horizontalLineTo(6.4f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowBidirectionalLeftRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalLeftRight28: ImageVector? = null
