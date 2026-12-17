package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReply16: ImageVector
    get() {
        if (_ArrowReply16 != null) {
            return _ArrowReply16!!
        }
        _ArrowReply16 = ImageVector.Builder(
            name = "ArrowReply16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.78f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-3.5f, 3.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(4.56f, 8f)
                horizontalLineToRelative(3.69f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcTo(5.75f, 5.75f, 0f, false, false, 8.25f, 6.5f)
                horizontalLineTo(4.56f)
                lineToRelative(2.22f, -2.22f)
                close()
            }
        }.build()
        return _ArrowReply16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply16: ImageVector? = null
