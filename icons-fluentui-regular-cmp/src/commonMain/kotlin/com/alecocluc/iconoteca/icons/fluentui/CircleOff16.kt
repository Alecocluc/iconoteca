package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleOff16: ImageVector
    get() {
        if (_CircleOff16 != null) {
            return _CircleOff16!!
        }
        _CircleOff16 = ImageVector.Builder(
            name = "CircleOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.57f, -1.56f)
                arcToRelative(7f, 7f, 0f, false, true, -9.87f, -9.87f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(2.27f, 2.98f)
                arcToRelative(6f, 6f, 0f, false, false, 8.45f, 8.45f)
                lineTo(3.42f, 4.13f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineToRelative(-0.73f, -0.72f)
                arcToRelative(6f, 6f, 0f, false, false, -8.22f, -8.22f)
                lineToRelative(-0.72f, -0.73f)
                arcTo(6.97f, 6.97f, 0f, false, true, 8f, 1f)
                close()
            }
        }.build()
        return _CircleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff16: ImageVector? = null
