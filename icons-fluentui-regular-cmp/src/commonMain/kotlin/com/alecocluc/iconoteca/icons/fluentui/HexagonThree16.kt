package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HexagonThree16: ImageVector
    get() {
        if (_HexagonThree16 != null) {
            return _HexagonThree16!!
        }
        _HexagonThree16 = ImageVector.Builder(
            name = "HexagonThree16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.47f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, -0.5f)
                horizontalLineToRelative(2.32f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(1.16f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1f)
                lineTo(7.53f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, 0.5f)
                horizontalLineTo(4.34f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, -0.5f)
                lineTo(2.31f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1f)
                lineToRelative(1.16f, -2f)
                close()
                moveToRelative(3.2f, 0.5f)
                horizontalLineTo(4.33f)
                lineToRelative(-1.16f, 2f)
                lineToRelative(1.16f, 2f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.16f, -2f)
                lineToRelative(-1.16f, -2f)
                close()
                moveTo(3.46f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, -0.5f)
                horizontalLineToRelative(2.32f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(1.16f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1f)
                lineToRelative(-1.16f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, 0.5f)
                horizontalLineTo(4.34f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, -0.5f)
                lineToRelative(-1.16f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1f)
                lineToRelative(1.16f, -2f)
                close()
                moveToRelative(3.2f, 0.5f)
                horizontalLineTo(4.33f)
                lineToRelative(-1.16f, 2f)
                lineToRelative(1.16f, 2f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.16f, -2f)
                lineToRelative(-1.16f, -2f)
                close()
                moveTo(10.33f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.87f, 0.5f)
                lineToRelative(-1.16f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1f)
                lineToRelative(1.16f, 2f)
                curveToRelative(0.18f, 0.31f, 0.51f, 0.5f, 0.87f, 0.5f)
                horizontalLineToRelative(2.32f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, -0.5f)
                lineToRelative(1.16f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1f)
                lineToRelative(-1.16f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.87f, -0.5f)
                horizontalLineToRelative(-2.32f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.16f, 2f)
                lineToRelative(-1.16f, 2f)
                horizontalLineToRelative(-2.32f)
                lineTo(9.18f, 8f)
                lineToRelative(1.16f, -2f)
                close()
            }
        }.build()
        return _HexagonThree16!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonThree16: ImageVector? = null
