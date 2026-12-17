package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBidirectionalUpDown12: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown12 != null) {
            return _ArrowBidirectionalUpDown12!!
        }
        _ArrowBidirectionalUpDown12 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.78f, 4.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(6.5f, 3.31f)
                verticalLineTo(8.7f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(5f, 8.69f)
                verticalLineTo(3.3f)
                lineTo(3.78f, 4.53f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown12: ImageVector? = null
