package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookEye20: ImageVector
    get() {
        if (_NotebookEye20 != null) {
            return _NotebookEye20!!
        }
        _NotebookEye20 = ImageVector.Builder(
            name = "NotebookEye20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(6f, 7f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                close()
                moveTo(3f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.88f)
                curveToRelative(0.28f, -0.32f, 0.5f, -0.65f, 0.69f, -0.98f)
                verticalLineTo(17f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7.2f)
                curveToRelative(-0.35f, 0.1f, -0.69f, 0.22f, -1f, 0.37f)
                verticalLineTo(4f)
                close()
                moveToRelative(13f, 2f)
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
                moveTo(1f, 15.5f)
                curveTo(1f, 14.32f, 2.74f, 12f, 5.5f, 12f)
                reflectiveCurveToRelative(4.5f, 2.3f, 4.5f, 3.5f)
                curveToRelative(0f, 1.18f, -1.74f, 3.5f, -4.5f, 3.5f)
                reflectiveCurveTo(1f, 16.7f, 1f, 15.5f)
                close()
                moveToRelative(3.11f, 2.08f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 2.78f, -4.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.78f, 4.16f)
                close()
                moveToRelative(2.64f, -1.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.5f, -1.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.5f, 1.66f)
                close()
            }
        }.build()
        return _NotebookEye20!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookEye20: ImageVector? = null
