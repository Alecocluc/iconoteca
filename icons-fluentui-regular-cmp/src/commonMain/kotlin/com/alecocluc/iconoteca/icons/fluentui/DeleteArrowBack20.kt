package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteArrowBack20: ImageVector
    get() {
        if (_DeleteArrowBack20 != null) {
            return _DeleteArrowBack20!!
        }
        _DeleteArrowBack20 = ImageVector.Builder(
            name = "DeleteArrowBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.05f)
                lineToRelative(-0.49f, 4.2f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.98f, -0.18f)
                lineTo(15.44f, 5f)
                horizontalLineTo(4.56f)
                lineToRelative(1.18f, 10.23f)
                arcTo(2f, 2f, 0f, false, false, 7.73f, 17f)
                horizontalLineTo(9.6f)
                curveToRelative(0.18f, 0.36f, 0.4f, 0.7f, 0.66f, 1f)
                horizontalLineTo(7.73f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, -2.66f)
                lineTo(3.55f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 16.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _DeleteArrowBack20!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteArrowBack20: ImageVector? = null
