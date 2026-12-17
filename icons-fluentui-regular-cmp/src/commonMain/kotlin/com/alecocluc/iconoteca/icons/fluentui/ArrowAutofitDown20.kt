package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitDown20: ImageVector
    get() {
        if (_ArrowAutofitDown20 != null) {
            return _ArrowAutofitDown20!!
        }
        _ArrowAutofitDown20 = ImageVector.Builder(
            name = "ArrowAutofitDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.14f, 15.2f)
                lineTo(15f, 16.36f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(13.87f)
                lineToRelative(-1.14f, -1.18f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(1.82f, 1.88f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.08f, 0f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, -0.7f)
                close()
                moveTo(5f, 17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ArrowAutofitDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitDown20: ImageVector? = null
