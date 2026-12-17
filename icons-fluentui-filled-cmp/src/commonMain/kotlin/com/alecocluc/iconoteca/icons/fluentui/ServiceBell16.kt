package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ServiceBell16: ImageVector
    get() {
        if (_ServiceBell16 != null) {
            return _ServiceBell16!!
        }
        _ServiceBell16 = ImageVector.Builder(
            name = "ServiceBell16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.34f)
                arcTo(6f, 6f, 0f, false, false, 2f, 9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(6f, 6f, 0f, false, false, -4f, -5.66f)
                verticalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(7.5f, 6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                arcToRelative(4f, 4f, 0f, false, true, 3.28f, 1.71f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.82f, 0.58f)
                arcTo(3f, 3f, 0f, false, false, 8f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _ServiceBell16!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceBell16: ImageVector? = null
