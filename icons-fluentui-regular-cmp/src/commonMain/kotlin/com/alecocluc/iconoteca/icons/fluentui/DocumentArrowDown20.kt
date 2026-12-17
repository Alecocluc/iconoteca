package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentArrowDown20: ImageVector
    get() {
        if (_DocumentArrowDown20 != null) {
            return _DocumentArrowDown20!!
        }
        _DocumentArrowDown20 = ImageVector.Builder(
            name = "DocumentArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5.2f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3.6f)
                curveToRelative(-0.18f, 0.36f, -0.4f, 0.7f, -0.66f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveTo(5.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-2.35f, -4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(5f, 15.29f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.14f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _DocumentArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowDown20: ImageVector? = null
