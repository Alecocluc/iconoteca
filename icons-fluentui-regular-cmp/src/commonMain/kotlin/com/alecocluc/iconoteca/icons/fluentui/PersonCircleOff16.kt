package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff16: ImageVector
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
                moveToRelative(2.27f, 2.98f)
                arcToRelative(6f, 6f, 0f, false, false, 8.45f, 8.45f)
                lineToRelative(-1.02f, -1.02f)
                curveToRelative(-0.55f, 0.55f, -1.47f, 0.94f, -2.85f, 0.94f)
                curveToRelative(-2.5f, 0f, -3.5f, -1.25f, -3.5f, -2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1.8f)
                lineTo(3.41f, 4.13f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineToRelative(-0.73f, -0.72f)
                arcToRelative(6f, 6f, 0f, false, false, -8.22f, -8.22f)
                lineToRelative(-0.72f, -0.73f)
                arcTo(6.97f, 6.97f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.21f, 3.59f)
                lineToRelative(-2.8f, -2.8f)
                arcTo(2f, 2f, 0f, false, true, 8f, 3.5f)
                close()
            }
        }.build()
        return _PersonCircleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff16: ImageVector? = null
