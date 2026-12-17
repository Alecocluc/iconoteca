package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReply24: ImageVector
    get() {
        if (_ArrowReply24 != null) {
            return _ArrowReply24!!
        }
        _ArrowReply24 = ImageVector.Builder(
            name = "ArrowReply24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.28f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-5f, 5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(5.56f, 11.5f)
                horizontalLineToRelative(7.69f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(7.75f, 7.75f, 0f, false, false, 13.25f, 10f)
                horizontalLineTo(5.56f)
                lineToRelative(3.72f, -3.72f)
                close()
            }
        }.build()
        return _ArrowReply24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply24: ImageVector? = null
