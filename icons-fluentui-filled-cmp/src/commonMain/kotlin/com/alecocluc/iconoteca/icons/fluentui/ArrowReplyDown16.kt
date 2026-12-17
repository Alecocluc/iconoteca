package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyDown16: ImageVector
    get() {
        if (_ArrowReplyDown16 != null) {
            return _ArrowReplyDown16!!
        }
        _ArrowReplyDown16 = ImageVector.Builder(
            name = "ArrowReplyDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.56f, 8f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-3.5f, 3.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(4.56f, 9.5f)
                horizontalLineToRelative(3.69f)
                arcTo(5.75f, 5.75f, 0f, false, false, 14f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                curveTo(12.5f, 6.1f, 10.6f, 8f, 8.25f, 8f)
                horizontalLineTo(4.56f)
                close()
            }
        }.build()
        return _ArrowReplyDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyDown16: ImageVector? = null
