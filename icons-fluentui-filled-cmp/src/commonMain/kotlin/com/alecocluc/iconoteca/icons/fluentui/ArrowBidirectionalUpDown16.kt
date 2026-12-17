package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalUpDown16: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown16 != null) {
            return _ArrowBidirectionalUpDown16!!
        }
        _ArrowBidirectionalUpDown16 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.28f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(8.5f, 4.56f)
                verticalLineToRelative(6.88f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(7f, 11.44f)
                verticalLineTo(4.56f)
                lineTo(5.28f, 6.28f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown16: ImageVector? = null
