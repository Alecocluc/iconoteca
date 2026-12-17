package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple16: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple16 != null) {
            return _ArrowFlowSquareMultiple16!!
        }
        _ArrowFlowSquareMultiple16 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(9.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(7.18f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.18f, 6f)
                horizontalLineToRelative(0.07f)
                arcToRelative(2f, 2f, 0f, false, true, 1.6f, 0.8f)
                arcTo(3f, 3f, 0f, false, false, 8.25f, 8f)
                horizontalLineToRelative(1.04f)
                lineTo(8.15f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9.29f, 7f)
                horizontalLineTo(8.25f)
                arcToRelative(2f, 2f, 0f, false, true, -1.6f, -0.8f)
                arcTo(3f, 3f, 0f, false, false, 4.25f, 5f)
                horizontalLineToRelative(-0.07f)
                arcTo(1.75f, 1.75f, 0f, false, false, 2.1f, 3.8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-7f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple16: ImageVector? = null
