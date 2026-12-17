package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyAll20: ImageVector
    get() {
        if (_ArrowReplyAll20 != null) {
            return _ArrowReplyAll20!!
        }
        _ArrowReplyAll20 = ImageVector.Builder(
            name = "ArrowReplyAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.78f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.81f, 8.75f)
                lineToRelative(3.97f, -3.97f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(8.06f, 9.5f)
                horizontalLineToRelative(2.69f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -4f, -3.25f, -7.25f, -7.25f, -7.25f)
                horizontalLineTo(8.06f)
                lineToRelative(3.22f, -3.22f)
                close()
            }
        }.build()
        return _ArrowReplyAll20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll20: ImageVector? = null
