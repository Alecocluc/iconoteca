package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepBack20: ImageVector
    get() {
        if (_ArrowStepBack20 != null) {
            return _ArrowStepBack20!!
        }
        _ArrowStepBack20 = ImageVector.Builder(
            name = "ArrowStepBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.85f, 3.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(4.71f, 7f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, true, 6.94f, 4.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.88f, 0.5f)
                arcTo(7f, 7f, 0f, false, false, 10f, 8f)
                horizontalLineTo(4.7f)
                lineToRelative(3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(3.15f, 7.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.01f, -0.72f)
                lineToRelative(4f, -4f)
                curveToRelative(0.19f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(8f, 15f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _ArrowStepBack20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepBack20: ImageVector? = null
