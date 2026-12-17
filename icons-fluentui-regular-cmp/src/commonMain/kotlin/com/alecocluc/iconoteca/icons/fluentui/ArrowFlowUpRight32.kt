package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowUpRight32: ImageVector
    get() {
        if (_ArrowFlowUpRight32 != null) {
            return _ArrowFlowUpRight32!!
        }
        _ArrowFlowUpRight32 = ImageVector.Builder(
            name = "ArrowFlowUpRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.2f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(4.79f, 4.8f)
                horizontalLineTo(19f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.1f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7.59f)
                lineToRelative(-4.8f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(6.5f, -6.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-6.5f, -6.5f)
                close()
                moveTo(11f, 22.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowUpRight32: ImageVector? = null
