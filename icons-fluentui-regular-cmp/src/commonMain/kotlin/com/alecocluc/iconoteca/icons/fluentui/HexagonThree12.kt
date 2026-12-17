package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HexagonThree12: ImageVector
    get() {
        if (_HexagonThree12 != null) {
            return _HexagonThree12!!
        }
        _HexagonThree12 = ImageVector.Builder(
            name = "HexagonThree12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.58f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.87f, 0.5f)
                lineToRelative(-0.58f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1f)
                lineToRelative(0.58f, 1f)
                curveToRelative(0.18f, 0.31f, 0.51f, 0.5f, 0.87f, 0.5f)
                horizontalLineToRelative(1.16f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, -0.5f)
                lineToRelative(0.58f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1f)
                lineTo(5.6f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.87f, -0.5f)
                horizontalLineTo(3.58f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(1.16f)
                lineToRelative(0.58f, 1f)
                lineToRelative(-0.58f, 1f)
                horizontalLineTo(3.58f)
                lineTo(3f, 3.5f)
                lineToRelative(0.58f, -1f)
                close()
                moveToRelative(3.47f, 2f)
                arcTo(1f, 1f, 0f, false, true, 7.9f, 4f)
                horizontalLineToRelative(1.16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(0.58f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1f)
                lineToRelative(-0.58f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, 0.5f)
                horizontalLineTo(7.91f)
                arcToRelative(1f, 1f, 0f, false, true, -0.86f, -0.5f)
                lineToRelative(-0.58f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1f)
                lineToRelative(0.58f, -1f)
                close()
                moveToRelative(2.02f, 0.5f)
                horizontalLineTo(7.91f)
                lineToRelative(-0.58f, 1f)
                lineToRelative(0.58f, 1f)
                horizontalLineToRelative(1.16f)
                lineToRelative(0.58f, -1f)
                lineToRelative(-0.58f, -1f)
                close()
                moveTo(2.71f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, -0.5f)
                horizontalLineToRelative(1.16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(0.58f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1f)
                lineToRelative(-0.58f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, 0.5f)
                horizontalLineTo(3.58f)
                arcToRelative(1f, 1f, 0f, false, true, -0.87f, -0.5f)
                lineToRelative(-0.58f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1f)
                lineToRelative(0.58f, -1f)
                close()
                moveToRelative(2.03f, 0.5f)
                horizontalLineTo(3.58f)
                lineTo(3f, 8.5f)
                lineToRelative(0.58f, 1f)
                horizontalLineToRelative(1.16f)
                lineToRelative(0.58f, -1f)
                lineToRelative(-0.58f, -1f)
                close()
            }
        }.build()
        return _HexagonThree12!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonThree12: ImageVector? = null
