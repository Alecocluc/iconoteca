package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitWidthDotted20: ImageVector
    get() {
        if (_ArrowAutofitWidthDotted20 != null) {
            return _ArrowAutofitWidthDotted20!!
        }
        _ArrowAutofitWidthDotted20 = ImageVector.Builder(
            name = "ArrowAutofitWidthDotted20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.2f, 16.14f)
                lineToRelative(1.7f, -1.64f)
                lineToRelative(-1.7f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, -0.72f)
                lineToRelative(1.88f, 1.82f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.79f, 0f, 1.08f)
                lineToRelative(-1.88f, 1.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.72f)
                close()
                moveTo(17f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(5f)
                close()
                moveToRelative(-2f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                close()
                moveTo(7f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                close()
                moveToRelative(-6.19f, 1.64f)
                lineToRelative(-1.7f, -1.64f)
                lineToRelative(1.7f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.72f)
                lineToRelative(-1.88f, 1.82f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.79f, 0f, 1.08f)
                lineToRelative(1.89f, 1.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.69f, -0.72f)
                close()
            }
        }.build()
        return _ArrowAutofitWidthDotted20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidthDotted20: ImageVector? = null
