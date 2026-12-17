package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinRecycle20: ImageVector
    get() {
        if (_BinRecycle20 != null) {
            return _BinRecycle20!!
        }
        _BinRecycle20 = ImageVector.Builder(
            name = "BinRecycle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-2f, 1f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.06f)
                lineToRelative(1.35f, 11.67f)
                arcTo(2f, 2f, 0f, false, false, 6.84f, 18f)
                horizontalLineToRelative(6.32f)
                arcToRelative(2f, 2f, 0f, false, false, 1.99f, -1.77f)
                lineTo(16.5f, 4.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.04f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(7.8f, 3.75f)
                lineToRelative(0.45f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.87f, 0.5f)
                lineToRelative(-0.45f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0f)
                lineToRelative(-0.45f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.87f, -0.5f)
                lineToRelative(0.45f, -0.78f)
                curveToRelative(0.58f, -1f, 2.02f, -1f, 2.6f, 0f)
                close()
                moveToRelative(0.86f, 3.5f)
                lineToRelative(-0.1f, -0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.86f, -0.5f)
                lineToRelative(0.11f, 0.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 2.25f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.75f)
                close()
                moveTo(9f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.25f)
                lineToRelative(0.1f, -0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(-0.1f, 0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, 0.75f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _BinRecycle20!!
    }

@Suppress("ObjectPropertyName")
private var _BinRecycle20: ImageVector? = null
