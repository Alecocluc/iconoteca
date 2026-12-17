package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyMultiple20: ImageVector
    get() {
        if (_KeyMultiple20 != null) {
            return _KeyMultiple20!!
        }
        _KeyMultiple20 = ImageVector.Builder(
            name = "KeyMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10f, 2f)
                lineToRelative(0.32f, 0.01f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.09f, 7.96f)
                lineToRelative(-0.73f, 0.74f)
                verticalLineToRelative(1.69f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineTo(2.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                verticalLineToRelative(-2.86f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.18f, -0.42f)
                lineToRelative(3.98f, -3.99f)
                arcTo(4f, 4f, 0f, false, true, 10f, 2f)
                close()
                moveTo(9f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 7f, 3.74f)
                verticalLineToRelative(2.05f)
                lineToRelative(0.78f, 0.79f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0f, 0.84f)
                lineTo(15.71f, 15f)
                lineToRelative(1.06f, 1.07f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.04f, 0.89f)
                lineToRelative(-2.36f, 1.88f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.74f, 0f)
                lineToRelative(-2.4f, -1.92f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.23f, -0.47f)
                verticalLineToRelative(-6.2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9f, 6.5f)
                close()
                moveToRelative(5.25f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _KeyMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyMultiple20: ImageVector? = null
