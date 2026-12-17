package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyAll32: ImageVector
    get() {
        if (_ArrowReplyAll32 != null) {
            return _ArrowReplyAll32!!
        }
        _ArrowReplyAll32 = ImageVector.Builder(
            name = "ArrowReplyAll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.13f, 6.37f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-6.11f, 6.12f)
                lineToRelative(6.11f, 6.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-7f, -7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(7f, -7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(7f, 0f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(14.27f, 13f)
                horizontalLineToRelative(2.48f)
                curveTo(23.52f, 13f, 29f, 18.48f, 29f, 25.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(9.75f, 9.75f, 0f, false, false, -9.75f, -9.75f)
                horizontalLineToRelative(-2.48f)
                lineToRelative(4.86f, 4.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-7f, -7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(7f, -7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll32: ImageVector? = null
