package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineHorizontal4Search20: ImageVector
    get() {
        if (_LineHorizontal4Search20 != null) {
            return _LineHorizontal4Search20!!
        }
        _LineHorizontal4Search20 = ImageVector.Builder(
            name = "LineHorizontal4Search20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10f)
                curveToRelative(1.06f, 0f, 2.04f, -0.37f, 2.8f, -0.98f)
                lineToRelative(3.85f, 3.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(16.02f, 8.3f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 10f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveToRelative(0.02f, 9f)
                horizontalLineToRelative(3.36f)
                lineToRelative(1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10.02f)
                close()
                moveTo(2.5f, 3f)
                horizontalLineToRelative(5.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(5.1f, 5f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.1f)
                close()
                moveTo(2f, 15.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _LineHorizontal4Search20!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal4Search20: ImageVector? = null
