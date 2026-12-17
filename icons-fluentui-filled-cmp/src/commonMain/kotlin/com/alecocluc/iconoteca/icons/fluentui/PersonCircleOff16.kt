package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff16: ImageVector
    get() {
        if (_PersonCircleOff16 != null) {
            return _PersonCircleOff16!!
        }
        _PersonCircleOff16 = ImageVector.Builder(
            name = "PersonCircleOff16",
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
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineToRelative(-1.57f, -1.56f)
                arcToRelative(7f, 7f, 0f, false, true, -9.87f, -9.87f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(6f, 8.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.25f, 1f, 2.5f, 3.5f, 2.5f)
                curveToRelative(1.38f, 0f, 2.3f, -0.39f, 2.85f, -0.94f)
                lineTo(7.8f, 8.5f)
                horizontalLineTo(6f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineTo(9.2f, 7.1f)
                arcToRelative(2f, 2f, 0f, true, false, -2.8f, -2.8f)
                lineTo(4.23f, 2.1f)
                arcTo(6.97f, 6.97f, 0f, false, true, 8f, 1f)
                close()
            }
        }.build()
        return _PersonCircleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff16: ImageVector? = null
