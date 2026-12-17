package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple32: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple32 != null) {
            return _ArrowFlowSquareMultiple32!!
        }
        _ArrowFlowSquareMultiple32 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 8.11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 12.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 4.7f, -3.8f, 8.5f, -8.5f, 8.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.39f, -3.5f)
                horizontalLineTo(19.5f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(8.11f)
                close()
                moveTo(19.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 24f, 7.5f)
                verticalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-6.15f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.33f, -2.27f)
                curveToRelative(1.24f, 0.23f, 2.36f, 0.94f, 3.1f, 2f)
                arcTo(6.86f, 6.86f, 0f, false, false, 16.05f, 16f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                lineToRelative(2.3f, 2.3f)
                horizontalLineToRelative(-1.54f)
                arcToRelative(4.86f, 4.86f, 0f, false, true, -3.98f, -2.07f)
                arcToRelative(6.86f, 6.86f, 0f, false, false, -4.7f, -2.87f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3.1f, 6.62f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(12f)
                close()
                moveTo(4f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple32: ImageVector? = null
