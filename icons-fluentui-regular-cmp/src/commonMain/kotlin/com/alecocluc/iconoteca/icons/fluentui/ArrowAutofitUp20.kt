package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitUp20: ImageVector
    get() {
        if (_ArrowAutofitUp20 != null) {
            return _ArrowAutofitUp20!!
        }
        _ArrowAutofitUp20 = ImageVector.Builder(
            name = "ArrowAutofitUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.14f, 4.8f)
                lineTo(15f, 3.64f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(3.63f)
                lineTo(12.86f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, -0.7f)
                lineToRelative(1.82f, -1.88f)
                curveToRelative(0.3f, -0.3f, 0.79f, -0.3f, 1.08f, 0f)
                lineToRelative(1.82f, 1.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.72f, 0.7f)
                close()
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ArrowAutofitUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitUp20: ImageVector? = null
