package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple24: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple24 != null) {
            return _ArrowFlowSquareMultiple24!!
        }
        _ArrowFlowSquareMultiple24 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 6.01f)
                curveToRelative(1.68f, 0.13f, 3f, 1.53f, 3f, 3.24f)
                verticalLineToRelative(6.5f)
                curveTo(22f, 19.2f, 19.2f, 22f, 15.75f, 22f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 19f)
                horizontalLineToRelative(8.74f)
                curveTo(17.1f, 19f, 19f, 17.1f, 19f, 14.75f)
                verticalLineTo(6.01f)
                close()
                moveTo(14.75f, 2f)
                curveTo(16.55f, 2f, 18f, 3.46f, 18f, 5.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-4.62f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.13f, 8.5f)
                horizontalLineToRelative(0.47f)
                curveToRelative(1.1f, 0f, 2.15f, 0.53f, 2.79f, 1.44f)
                arcTo(4.93f, 4.93f, 0f, false, false, 12.4f, 12f)
                horizontalLineToRelative(1.04f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.72f, 1.72f)
                horizontalLineTo(12.4f)
                curveToRelative(-1.1f, 0f, -2.15f, -0.53f, -2.79f, -1.44f)
                arcTo(4.93f, 4.93f, 0f, false, false, 5.6f, 7f)
                horizontalLineToRelative(-0.47f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.36f)
                verticalLineToRelative(-0.11f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(-12f, 4.75f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple24: ImageVector? = null
