package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookArrowCurveDown20: ImageVector
    get() {
        if (_NotebookArrowCurveDown20 != null) {
            return _NotebookArrowCurveDown20!!
        }
        _NotebookArrowCurveDown20 = ImageVector.Builder(
            name = "NotebookArrowCurveDown20",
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
                moveToRelative(-4.4f, 4f)
                curveToRelative(0.31f, 0.16f, 0.65f, 0.3f, 1f, 0.4f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.66f, -1f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5.6f)
                close()
                moveTo(16f, 6f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                close()
                moveToRelative(0.5f, 3.5f)
                horizontalLineTo(16f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(16f, 13f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(16f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _NotebookArrowCurveDown20!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookArrowCurveDown20: ImageVector? = null
