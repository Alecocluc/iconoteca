package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineHorizontal4Search16: ImageVector
    get() {
        if (_LineHorizontal4Search16 != null) {
            return _LineHorizontal4Search16!!
        }
        _LineHorizontal4Search16 = ImageVector.Builder(
            name = "LineHorizontal4Search16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(13.3f, 6.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 10.5f, 8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(3.29f, 2.9f)
                lineToRelative(-0.91f, -0.9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                curveToRelative(0.1f, 0f, 0.2f, -0.03f, 0.29f, -0.1f)
                close()
                moveTo(6.76f, 7f)
                curveToRelative(-0.2f, -0.3f, -0.38f, -0.64f, -0.5f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.26f)
                close()
                moveToRelative(-0.5f, -4f)
                curveToRelative(-0.12f, 0.32f, -0.2f, 0.65f, -0.23f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.76f)
                close()
                moveTo(2.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _LineHorizontal4Search16!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal4Search16: ImageVector? = null
