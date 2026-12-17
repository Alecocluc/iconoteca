package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning32: ImageVector
    get() {
        if (_Warning32 != null) {
            return _Warning32!!
        }
        _Warning32 = ImageVector.Builder(
            name = "Warning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.07f, 4.3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7.86f, 0f)
                lineToRelative(9.5f, 17f)
                curveToRelative(1.67f, 3f, -0.5f, 6.7f, -3.94f, 6.7f)
                horizontalLineTo(6.51f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.93f, -6.7f)
                lineToRelative(9.5f, -17f)
                close()
                moveToRelative(6.11f, 0.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.36f, 0f)
                lineToRelative(-9.5f, 17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.51f, 26f)
                horizontalLineToRelative(18.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.19f, -3.72f)
                lineToRelative(-9.5f, -17f)
                close()
                moveTo(16f, 19.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Warning32!!
    }

@Suppress("ObjectPropertyName")
private var _Warning32: ImageVector? = null
