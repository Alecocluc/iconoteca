package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowSquareMultiple32: ImageVector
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
                horizontalLineToRelative(2.1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 27f)
                horizontalLineToRelative(8f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.5f, -2.3f)
                verticalLineTo(8.12f)
                close()
                moveTo(19.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 24f, 7.5f)
                verticalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-6.4f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(6.4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 5f)
                horizontalLineToRelative(-12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.43f, 1.93f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -2.03f, -0.04f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(12f)
                close()
                moveTo(4f, 8.25f)
                curveToRelative(0.6f, 0f, 1.12f, 0.3f, 1.44f, 0.75f)
                curveToRelative(2.25f, 0f, 4.35f, 1.1f, 5.63f, 2.93f)
                arcTo(4.86f, 4.86f, 0f, false, false, 15.05f, 14f)
                horizontalLineToRelative(2.04f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.4f)
                lineToRelative(2.3f, -2.3f)
                horizontalLineToRelative(-2.04f)
                arcToRelative(6.86f, 6.86f, 0f, false, true, -5.62f, -2.93f)
                arcTo(4.86f, 4.86f, 0f, false, false, 5.45f, 11f)
                horizontalLineToRelative(-0.01f)
                arcTo(1.75f, 1.75f, 0f, true, true, 4f, 8.25f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple32: ImageVector? = null
