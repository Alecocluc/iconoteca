package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ServiceBell20: ImageVector
    get() {
        if (_ServiceBell20 != null) {
            return _ServiceBell20!!
        }
        _ServiceBell20 = ImageVector.Builder(
            name = "ServiceBell20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8.5f)
                curveToRelative(0.42f, 0f, 0.84f, 0f, 1.27f, 0.16f)
                curveToRelative(0.41f, 0.15f, 0.87f, 0.45f, 1.31f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, -0.56f)
                arcToRelative(3.66f, 3.66f, 0f, false, false, -1.81f, -1.5f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, -1.59f, -0.22f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(8f, 5f)
                verticalLineToRelative(0.79f)
                arcToRelative(7f, 7f, 0f, false, false, -5f, 6.71f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(7f, 7f, 0f, false, false, -5f, -6.71f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.57f)
                arcToRelative(7.06f, 7.06f, 0f, false, false, -2f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(6f, 6f, 0f, false, true, 5.98f, 5.5f)
                horizontalLineTo(4.02f)
                arcTo(6f, 6f, 0f, false, true, 10f, 6.5f)
                close()
                moveTo(3.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(3f, 15.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ServiceBell20!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceBell20: ImageVector? = null
