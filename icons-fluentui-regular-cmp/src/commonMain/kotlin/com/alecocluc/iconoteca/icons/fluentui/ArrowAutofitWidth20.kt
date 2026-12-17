package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitWidth20: ImageVector
    get() {
        if (_ArrowAutofitWidth20 != null) {
            return _ArrowAutofitWidth20!!
        }
        _ArrowAutofitWidth20 = ImageVector.Builder(
            name = "ArrowAutofitWidth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.37f, 15f)
                lineToRelative(-1.18f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.72f)
                lineToRelative(1.88f, -1.82f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                lineToRelative(-1.88f, -1.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.72f)
                lineTo(16.38f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3.87f)
                close()
                moveTo(15f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                close()
                moveTo(4.81f, 16.14f)
                lineTo(3.63f, 15f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(3.63f)
                lineToRelative(1.18f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.72f)
                lineToRelative(-1.88f, 1.82f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.79f, 0f, 1.08f)
                lineToRelative(1.89f, 1.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.69f, -0.72f)
                close()
            }
        }.build()
        return _ArrowAutofitWidth20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidth20: ImageVector? = null
