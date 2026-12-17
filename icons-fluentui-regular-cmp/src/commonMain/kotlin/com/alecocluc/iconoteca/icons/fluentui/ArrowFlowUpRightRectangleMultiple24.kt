package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowUpRightRectangleMultiple24: ImageVector
    get() {
        if (_ArrowFlowUpRightRectangleMultiple24 != null) {
            return _ArrowFlowUpRightRectangleMultiple24!!
        }
        _ArrowFlowUpRightRectangleMultiple24 = ImageVector.Builder(
            name = "ArrowFlowUpRightRectangleMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(17.53f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.97f, 2.97f)
                horizontalLineTo(14.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.82f, -0.57f, 1.51f, -1.33f, 1.7f)
                arcToRelative(4f, 4f, 0f, true, false, 0.02f, 1.52f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.81f, -3.22f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(4.94f)
                lineToRelative(-2.97f, 2.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4.25f, -4.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4.25f, -4.25f)
                close()
                moveTo(3.5f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowUpRightRectangleMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowUpRightRectangleMultiple24: ImageVector? = null
