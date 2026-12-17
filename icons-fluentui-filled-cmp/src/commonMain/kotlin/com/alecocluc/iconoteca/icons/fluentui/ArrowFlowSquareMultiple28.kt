package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple28: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple28 != null) {
            return _ArrowFlowSquareMultiple28!!
        }
        _ArrowFlowSquareMultiple28 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7.08f)
                curveToRelative(1.71f, 0.35f, 3f, 1.86f, 3f, 3.67f)
                verticalLineToRelative(8f)
                curveTo(25f, 22.2f, 22.2f, 25f, 18.75f, 25f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.68f, -3f)
                horizontalLineToRelative(10.19f)
                arcTo(4.75f, 4.75f, 0f, false, false, 22f, 17.25f)
                verticalLineTo(7.08f)
                close()
                moveTo(17.26f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 17.25f, 21f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 17.25f)
                verticalLineToRelative(-5.36f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6.4f, 10f)
                horizontalLineToRelative(0.35f)
                curveToRelative(1.34f, 0f, 2.6f, 0.63f, 3.4f, 1.7f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 4.6f, 2.3f)
                horizontalLineToRelative(1.69f)
                lineToRelative(-2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.22f, 2.22f)
                horizontalLineToRelative(-1.69f)
                curveToRelative(-1.34f, 0f, -2.6f, -0.63f, -3.4f, -1.7f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -4.6f, -2.3f)
                horizontalLineToRelative(-0.36f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 6.6f)
                curveTo(3.08f, 4.6f, 4.73f, 3f, 6.75f, 3f)
                horizontalLineToRelative(10.5f)
                close()
                moveTo(3.75f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple28: ImageVector? = null
