package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PipelineArrowCurveDown20: ImageVector
    get() {
        if (_PipelineArrowCurveDown20 != null) {
            return _PipelineArrowCurveDown20!!
        }
        _PipelineArrowCurveDown20 = ImageVector.Builder(
            name = "PipelineArrowCurveDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(6.4f, 0.9f)
                lineToRelative(-0.9f, 0.9f)
                verticalLineTo(5.74f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.75f, 3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.54f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.71f)
                lineToRelative(1.75f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineTo(8.12f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                close()
                moveTo(2f, 9.74f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 3f, 1.24f)
                verticalLineToRelative(3.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(9.74f)
                close()
                moveTo(10.97f, 6f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6f, 10.98f)
                verticalLineTo(14f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.02f)
                close()
                moveToRelative(5.52f, -2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _PipelineArrowCurveDown20!!
    }

@Suppress("ObjectPropertyName")
private var _PipelineArrowCurveDown20: ImageVector? = null
