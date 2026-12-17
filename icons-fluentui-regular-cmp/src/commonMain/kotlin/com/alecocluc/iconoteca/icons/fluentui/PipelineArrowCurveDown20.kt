package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PipelineArrowCurveDown20: ImageVector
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
                moveTo(10.98f, 6f)
                curveToRelative(-0.03f, 0.34f, -0.1f, 0.68f, -0.18f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-0.35f, -0.03f, -0.68f, -0.1f, -1f, -0.19f)
                verticalLineToRelative(3.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4.1f)
                curveToRelative(-0.37f, -0.19f, -0.7f, -0.4f, -1f, -0.66f)
                verticalLineToRelative(4.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(-4.02f)
                close()
                moveToRelative(5.52f, -1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-11f, -4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(2.6f, 5.4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(6.37f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(3.9f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.9f, 0.9f)
                verticalLineTo(5.74f)
                curveTo(5.5f, 4.78f, 4.72f, 4f, 3.75f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.5f, 5.75f)
                verticalLineToRelative(1.54f)
                lineToRelative(0.9f, -0.9f)
                curveToRelative(0.2f, -0.19f, 0.51f, -0.19f, 0.7f, 0f)
                close()
            }
        }.build()
        return _PipelineArrowCurveDown20!!
    }

@Suppress("ObjectPropertyName")
private var _PipelineArrowCurveDown20: ImageVector? = null
