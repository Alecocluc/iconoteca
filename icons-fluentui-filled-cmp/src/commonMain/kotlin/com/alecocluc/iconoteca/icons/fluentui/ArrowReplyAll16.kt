package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyAll16: ImageVector
    get() {
        if (_ArrowReplyAll16 != null) {
            return _ArrowReplyAll16!!
        }
        _ArrowReplyAll16 = ImageVector.Builder(
            name = "ArrowReplyAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.03f, 3.22f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(7.81f, 6.5f)
                horizontalLineToRelative(0.44f)
                arcTo(5.75f, 5.75f, 0f, false, true, 14f, 12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveTo(12.5f, 9.9f, 10.6f, 8f, 8.25f, 8f)
                horizontalLineToRelative(-0.44f)
                lineToRelative(2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(-3.25f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(3.81f, 7.25f)
                lineToRelative(2.97f, 2.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll16: ImageVector? = null
