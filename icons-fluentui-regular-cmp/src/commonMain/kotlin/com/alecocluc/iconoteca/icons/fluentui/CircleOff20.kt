package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleOff20: ImageVector
    get() {
        if (_CircleOff20 != null) {
            return _CircleOff20!!
        }
        _CircleOff20 = ImageVector.Builder(
            name = "CircleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.29f, 16f)
                arcTo(8f, 8f, 0f, false, true, 4f, 4.7f)
                close()
                moveToRelative(10.58f, 10.6f)
                lineTo(4.71f, 5.41f)
                arcToRelative(7f, 7f, 0f, false, false, 9.87f, 9.87f)
                close()
                moveTo(17f, 10f)
                curveToRelative(0f, 1.39f, -0.4f, 2.69f, -1.1f, 3.77f)
                lineToRelative(0.72f, 0.73f)
                arcTo(8f, 8f, 0f, false, false, 5.5f, 3.39f)
                lineToRelative(0.72f, 0.71f)
                arcTo(7f, 7f, 0f, false, true, 17f, 10f)
                close()
            }
        }.build()
        return _CircleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff20: ImageVector? = null
