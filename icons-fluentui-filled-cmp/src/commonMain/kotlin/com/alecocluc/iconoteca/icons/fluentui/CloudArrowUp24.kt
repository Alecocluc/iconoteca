package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArrowUp24: ImageVector
    get() {
        if (_CloudArrowUp24 != null) {
            return _CloudArrowUp24!!
        }
        _CloudArrowUp24 = ImageVector.Builder(
            name = "CloudArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.08f, 8.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.05f, 4.97f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10.02f, 17f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
                moveTo(22f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4.8f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(16f, 14.71f)
                verticalLineToRelative(4.79f)
                close()
            }
        }.build()
        return _CloudArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowUp24: ImageVector? = null
