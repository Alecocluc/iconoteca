package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalLeftRight24: ImageVector
    get() {
        if (_ArrowBidirectionalLeftRight24 != null) {
            return _ArrowBidirectionalLeftRight24!!
        }
        _ArrowBidirectionalLeftRight24 = ImageVector.Builder(
            name = "ArrowBidirectionalLeftRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.46f, 6.54f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineTo(6.4f, 11f)
                horizontalLineTo(17.6f)
                lineToRelative(-3.05f, -3.04f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(4.75f, 4.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-4.75f, 4.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineTo(17.6f, 13f)
                horizontalLineTo(6.4f)
                lineToRelative(3.05f, 3.04f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.42f)
                lineTo(3.3f, 12.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(4.75f, -4.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowBidirectionalLeftRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalLeftRight24: ImageVector? = null
