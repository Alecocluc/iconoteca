package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudCube48: ImageVector
    get() {
        if (_CloudCube48 != null) {
            return _CloudCube48!!
        }
        _CloudCube48 = ImageVector.Builder(
            name = "CloudCube48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 7f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineTo(23f)
                verticalLineToRelative(-5.68f)
                arcToRelative(5f, 5f, 0f, false, true, 2.86f, -4.52f)
                lineToRelative(7f, -3.32f)
                arcToRelative(5f, 5f, 0f, false, true, 4.28f, 0f)
                lineToRelative(7f, 3.32f)
                arcToRelative(5f, 5f, 0f, false, true, 0.77f, 0.45f)
                arcTo(8.5f, 8.5f, 0f, false, false, 36.5f, 18f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 7f)
                close()
                moveToRelative(21f, 31.68f)
                verticalLineToRelative(-9.36f)
                arcToRelative(3f, 3f, 0f, false, false, -1.71f, -2.71f)
                lineToRelative(-7f, -3.32f)
                arcToRelative(3f, 3f, 0f, false, false, -2.58f, 0f)
                lineToRelative(-7f, 3.32f)
                arcTo(3f, 3f, 0f, false, false, 25f, 29.32f)
                verticalLineToRelative(9.36f)
                arcToRelative(3f, 3f, 0f, false, false, 1.71f, 2.7f)
                lineToRelative(7f, 3.33f)
                arcToRelative(3f, 3f, 0f, false, false, 2.58f, 0f)
                lineToRelative(7f, -3.32f)
                arcTo(3f, 3f, 0f, false, false, 45f, 38.68f)
                close()
                moveToRelative(-16.9f, -9.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -0.48f)
                lineTo(35f, 31.74f)
                lineToRelative(5.57f, -2.64f)
                arcToRelative(1f, 1f, 0f, false, true, 0.86f, 1.8f)
                lineTo(36f, 33.48f)
                verticalLineTo(40f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-6.52f)
                lineToRelative(-5.43f, -2.58f)
                arcToRelative(1f, 1f, 0f, false, true, -0.47f, -1.33f)
                close()
            }
        }.build()
        return _CloudCube48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube48: ImageVector? = null
