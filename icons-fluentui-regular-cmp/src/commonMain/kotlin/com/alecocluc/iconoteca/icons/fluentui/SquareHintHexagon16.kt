package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareHintHexagon16: ImageVector
    get() {
        if (_SquareHintHexagon16 != null) {
            return _SquareHintHexagon16!!
        }
        _SquareHintHexagon16 = ImageVector.Builder(
            name = "SquareHintHexagon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(2.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(2f, 3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0f, 4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(7f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveTo(4.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
                moveTo(5f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveToRelative(-2.5f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 9f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveTo(6.84f, 5f)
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
                horizontalLineTo(6.84f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.16f, 2f)
                lineToRelative(-1.16f, 2f)
                horizontalLineTo(6.84f)
                lineTo(5.68f, 8f)
                lineToRelative(1.16f, -2f)
                close()
            }
        }.build()
        return _SquareHintHexagon16!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHintHexagon16: ImageVector? = null
