package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CropInterim20: ImageVector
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
                moveTo(7f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.77f, 1.99f)
                lineToRelative(0.47f, 4.16f)
                arcTo(2f, 2f, 0f, false, false, 11f, 12f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.24f, -1.85f)
                lineTo(5.23f, 6f)
                arcTo(2f, 2f, 0f, false, false, 7f, 4f)
                close()
                moveToRelative(6.23f, 6.01f)
                lineToRelative(-0.47f, -4.16f)
                arcTo(2f, 2f, 0f, true, false, 10.26f, 3f)
                horizontalLineTo(6.74f)
                arcToRelative(2f, 2f, 0f, true, false, -2.5f, 2.85f)
                lineTo(3.78f, 10f)
                arcTo(2f, 2f, 0f, true, false, 5.73f, 13f)
                horizontalLineToRelative(5.54f)
                arcToRelative(2f, 2f, 0f, true, false, 1.96f, -2.99f)
                close()
                moveToRelative(0.74f, -2.4f)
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
