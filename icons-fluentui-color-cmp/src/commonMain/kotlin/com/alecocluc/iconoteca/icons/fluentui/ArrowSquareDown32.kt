package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowSquareDown32: ImageVector
    get() {
        if (_ArrowSquareDown32 != null) {
            return _ArrowSquareDown32!!
        }
        _ArrowSquareDown32 = ImageVector.Builder(
            name = "ArrowSquareDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(3.93f, 7.88f), end = Offset(24.36f, 24.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(11.69f, 10.08f), end = Offset(23f, 34.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22.7f, 15.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(17f, 19.58f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(9.59f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _ArrowSquareDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareDown32: ImageVector? = null
