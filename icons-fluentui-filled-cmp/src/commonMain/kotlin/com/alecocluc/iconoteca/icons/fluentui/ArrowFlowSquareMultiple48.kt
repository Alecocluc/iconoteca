package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple48: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple48 != null) {
            return _ArrowFlowSquareMultiple48!!
        }
        _ArrowFlowSquareMultiple48 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37f, 13.13f)
                curveToRelative(2.85f, 0.58f, 5f, 3.1f, 5f, 6.12f)
                verticalLineToRelative(10.5f)
                curveTo(42f, 36.52f, 36.52f, 42f, 29.75f, 42f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6.13f, -5f)
                horizontalLineToRelative(15.63f)
                curveToRelative(4.56f, 0f, 8.25f, -3.7f, 8.25f, -8.25f)
                verticalLineTo(13.13f)
                close()
                moveTo(28.75f, 6f)
                curveTo(32.2f, 6f, 35f, 8.8f, 35f, 12.25f)
                verticalLineToRelative(16.5f)
                curveTo(35f, 32.2f, 32.2f, 35f, 28.75f, 35f)
                horizontalLineToRelative(-16.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 28.75f)
                verticalLineToRelative(-8.63f)
                arcToRelative(4f, 4f, 0f, false, false, 4.8f, -2.62f)
                horizontalLineToRelative(0.82f)
                curveToRelative(2f, 0f, 3.86f, 1f, 4.96f, 2.68f)
                arcTo(8.43f, 8.43f, 0f, false, false, 23.63f, 24f)
                horizontalLineToRelative(3.1f)
                lineToRelative(-3.36f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -1.76f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(3.36f, 3.37f)
                horizontalLineToRelative(-3.1f)
                curveToRelative(-2f, 0f, -3.86f, -1f, -4.96f, -2.68f)
                arcTo(8.43f, 8.43f, 0f, false, false, 11.62f, 15f)
                horizontalLineToRelative(-0.82f)
                arcTo(4f, 4f, 0f, false, false, 6f, 12.38f)
                verticalLineToRelative(-0.13f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(7f, 14.25f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple48: ImageVector? = null
