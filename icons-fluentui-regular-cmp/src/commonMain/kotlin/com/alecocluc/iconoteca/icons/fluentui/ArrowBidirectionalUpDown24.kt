package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBidirectionalUpDown24: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown24 != null) {
            return _ArrowBidirectionalUpDown24!!
        }
        _ArrowBidirectionalUpDown24 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 5.63f)
                verticalLineToRelative(12.74f)
                lineToRelative(-3.46f, -3.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 1.04f)
                lineToRelative(4.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.08f, 0f)
                lineToRelative(4.75f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, -1.04f)
                lineToRelative(-3.46f, 3.64f)
                verticalLineTo(5.63f)
                lineToRelative(3.46f, 3.64f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, -1.04f)
                lineToRelative(-4.75f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 0f)
                lineToRelative(-4.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, 1.04f)
                lineToRelative(3.46f, -3.64f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown24: ImageVector? = null
