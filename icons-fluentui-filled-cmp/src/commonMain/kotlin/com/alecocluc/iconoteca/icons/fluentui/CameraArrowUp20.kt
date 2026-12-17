package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraArrowUp20: ImageVector
    get() {
        if (_CameraArrowUp20 != null) {
            return _CameraArrowUp20!!
        }
        _CameraArrowUp20 = ImageVector.Builder(
            name = "CameraArrowUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 5.9f, -0.76f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -3.66f, 3.66f)
                arcTo(3f, 3f, 0f, false, true, 7f, 10f)
                close()
                moveToRelative(3f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, 3.88f, 3.03f)
                arcTo(5.56f, 5.56f, 0f, false, true, 18f, 10.26f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-1.69f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.89f, 2f)
                horizontalLineTo(8.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(6.2f, 4f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(5.1f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.57f, -3.12f)
                arcTo(4f, 4f, 0f, false, true, 10f, 6f)
                close()
                moveToRelative(9f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, -2.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(14f, 13.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.14f)
                close()
            }
        }.build()
        return _CameraArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraArrowUp20: ImageVector? = null
