package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleMultipleSubtractCheckmark20: ImageVector
    get() {
        if (_CircleMultipleSubtractCheckmark20 != null) {
            return _CircleMultipleSubtractCheckmark20!!
        }
        _CircleMultipleSubtractCheckmark20 = ImageVector.Builder(
            name = "CircleMultipleSubtractCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 6f)
                arcTo(7f, 7f, 0f, false, false, 6f, 12.92f)
                arcTo(6f, 6f, 0f, true, true, 12.92f, 6f)
                close()
                moveToRelative(-3.8f, 0f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.2f)
                curveToRelative(0.44f, -0.38f, 0.92f, -0.72f, 1.42f, -1f)
                close()
                moveTo(19f, 13f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-3.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CircleMultipleSubtractCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleMultipleSubtractCheckmark20: ImageVector? = null
