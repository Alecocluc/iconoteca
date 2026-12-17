package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal4Search20: ImageVector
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
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(3.62f, 3.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-3.61f, -3.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 10f)
                close()
                moveToRelative(0f, -7.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(3.03f, 8.5f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(12.78f)
                close()
                moveTo(2.75f, 3f)
                horizontalLineTo(7.6f)
                curveToRelative(-0.24f, 0.47f, -0.41f, 0.97f, -0.5f, 1.5f)
                horizontalLineTo(2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(4.46f)
                curveToRelative(0.15f, 0.54f, 0.38f, 1.04f, 0.68f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(2f, 15.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _LineHorizontal4Search20!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal4Search20: ImageVector? = null
