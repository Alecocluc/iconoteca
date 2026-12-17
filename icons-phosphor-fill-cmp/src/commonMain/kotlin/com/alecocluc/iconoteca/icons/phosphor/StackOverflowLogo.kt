package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.StackOverflowLogo: ImageVector
    get() {
        if (_StackOverflowLogo != null) {
            return _StackOverflowLogo!!
        }
        _StackOverflowLogo = ImageVector.Builder(
            name = "StackOverflowLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(134.86f, 46.86f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(45.25f, 45.26f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 11.31f)
                lineTo(134.86f, 58.18f)
                arcTo(8f, 8f, 0f, false, true, 134.86f, 46.86f)
                close()
                moveTo(100.18f, 98.77f)
                arcToRelative(8f, 8f, 0f, false, true, 10.45f, -4.33f)
                lineToRelative(59.13f, 24.49f)
                arcToRelative(8f, 8f, 0f, false, true, -3.06f, 15.4f)
                arcToRelative(7.89f, 7.89f, 0f, false, true, -3.06f, -0.62f)
                lineToRelative(-59.13f, -24.49f)
                arcTo(8f, 8f, 0f, false, true, 100.18f, 98.77f)
                close()
                moveTo(96f, 152f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(104f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                horizontalLineTo(184f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _StackOverflowLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflowLogo: ImageVector? = null
