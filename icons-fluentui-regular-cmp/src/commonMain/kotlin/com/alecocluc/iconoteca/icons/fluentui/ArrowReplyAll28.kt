package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReplyAll28: ImageVector
    get() {
        if (_ArrowReplyAll28 != null) {
            return _ArrowReplyAll28!!
        }
        _ArrowReplyAll28 = ImageVector.Builder(
            name = "ArrowReplyAll28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 5.22f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-5.47f, 5.47f)
                lineToRelative(5.47f, 5.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-6f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(6f, -6f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(4.5f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(10.06f, 11f)
                horizontalLineToRelative(4.69f)
                curveTo(20.41f, 11f, 25f, 15.59f, 25f, 21.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(8.75f, 8.75f, 0f, false, false, -8.75f, -8.75f)
                horizontalLineToRelative(-4.69f)
                lineToRelative(4.72f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-6f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(6f, -6f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll28: ImageVector? = null
