package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleMultipleSubtractCheckmark20: ImageVector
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
                moveTo(7f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 4.92f, 4.08f)
                curveToRelative(0.32f, -0.05f, 0.66f, -0.08f, 1f, -0.08f)
                arcTo(6f, 6f, 0f, true, false, 6f, 12.92f)
                curveToRelative(0f, -0.34f, 0.03f, -0.68f, 0.08f, -1f)
                arcTo(5f, 5f, 0f, false, true, 7f, 2f)
                close()
                moveTo(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(11.35f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                close()
                moveTo(13f, 19f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
            }
        }.build()
        return _CircleMultipleSubtractCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleMultipleSubtractCheckmark20: ImageVector? = null
