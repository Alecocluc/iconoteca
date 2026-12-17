package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ServiceBell16: ImageVector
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
                moveTo(8f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.08f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, -2f, 0f)
                verticalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-2f, 1f)
                verticalLineToRelative(0.34f)
                arcTo(6f, 6f, 0f, false, false, 2f, 9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(6f, 6f, 0f, false, false, -4f, -5.66f)
                verticalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(2f, 1f)
                arcTo(5f, 5f, 0f, false, true, 12.98f, 9f)
                horizontalLineTo(3.02f)
                arcTo(5f, 5f, 0f, false, true, 8f, 4.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, 2.46f, 1.29f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.82f, -0.58f)
                arcTo(4f, 4f, 0f, false, false, 8f, 5.5f)
                close()
                moveTo(2.5f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(2f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ServiceBell16!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceBell16: ImageVector? = null
