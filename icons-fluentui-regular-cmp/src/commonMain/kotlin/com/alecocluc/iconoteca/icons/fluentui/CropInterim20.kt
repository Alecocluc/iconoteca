package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CropInterim20: ImageVector
    get() {
        if (_CropInterim20 != null) {
            return _CropInterim20!!
        }
        _CropInterim20 = ImageVector.Builder(
            name = "CropInterim20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-2f, -1f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -1.77f, 1.99f)
                lineToRelative(-0.47f, 4.16f)
                arcTo(2f, 2f, 0f, false, true, 6f, 12f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.24f, -1.85f)
                lineTo(11.77f, 6f)
                arcTo(2f, 2f, 0f, false, true, 10f, 4f)
                close()
                moveToRelative(1.27f, 9f)
                horizontalLineTo(5.73f)
                arcToRelative(2f, 2f, 0f, true, true, -1.96f, -2.99f)
                lineToRelative(0.47f, -4.16f)
                arcTo(2f, 2f, 0f, true, true, 6.74f, 3f)
                horizontalLineToRelative(3.53f)
                arcToRelative(2f, 2f, 0f, true, true, 2.5f, 2.85f)
                lineToRelative(0.46f, 4.16f)
                arcTo(2f, 2f, 0f, true, true, 11.27f, 13f)
                close()
                moveTo(3f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(2f, -9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(7f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(1.97f, -4.4f)
                arcTo(4.5f, 4.5f, 0f, true, true, 9.65f, 15f)
                horizontalLineToRelative(0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.72f)
                arcTo(5.48f, 5.48f, 0f, false, false, 18.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.65f, -5.43f)
                lineToRelative(0.12f, 1.03f)
                close()
            }
        }.build()
        return _CropInterim20!!
    }

@Suppress("ObjectPropertyName")
private var _CropInterim20: ImageVector? = null
