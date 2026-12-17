package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReplyAll48: ImageVector
    get() {
        if (_ArrowReplyAll48 != null) {
            return _ArrowReplyAll48!!
        }
        _ArrowReplyAll48 = ImageVector.Builder(
            name = "ArrowReplyAll48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.13f, 8.37f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(7.02f, 20.25f)
                lineToRelative(10.11f, 10.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-11f, -11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(11f, -11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(8f, 0f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(16.27f, 19f)
                horizontalLineToRelative(8.98f)
                curveTo(35.61f, 19f, 44f, 27.4f, 44f, 37.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                curveToRelative(0f, -8.97f, -7.28f, -16.25f, -16.25f, -16.25f)
                horizontalLineToRelative(-8.98f)
                lineToRelative(8.86f, 8.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-11f, -11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(11f, -11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll48: ImageVector? = null
