package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalUpDown24: ImageVector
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
                moveTo(7.97f, 9.69f)
                arcTo(1f, 1f, 0f, true, true, 6.54f, 8.3f)
                lineToRelative(4.75f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.45f, 0f)
                lineToRelative(4.75f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.46f, 1.38f)
                lineTo(13f, 6.5f)
                verticalLineToRelative(11f)
                lineToRelative(3.02f, -3.19f)
                arcToRelative(1f, 1f, 0f, true, true, 1.46f, 1.38f)
                lineToRelative(-4.76f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 0f)
                lineToRelative(-4.74f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.44f, -1.38f)
                lineTo(11f, 17.5f)
                verticalLineToRelative(-11f)
                lineTo(7.97f, 9.7f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown24: ImageVector? = null
