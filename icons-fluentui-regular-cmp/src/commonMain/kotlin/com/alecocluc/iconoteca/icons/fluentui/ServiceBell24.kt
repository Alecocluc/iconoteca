package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ServiceBell24: ImageVector
    get() {
        if (_ServiceBell24 != null) {
            return _ServiceBell24!!
        }
        _ServiceBell24 = ImageVector.Builder(
            name = "ServiceBell24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 3.4f, 1.76f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.24f, -0.86f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, -4.64f, -2.4f)
                close()
                moveToRelative(-2.25f, -3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(0.88f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, 5.75f, 7.87f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -3.68f, 2.42f, -6.8f, 5.75f, -7.86f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.56f)
                arcToRelative(8.33f, 8.33f, 0f, false, true, 2f, 0f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-7.7f, 8f)
                horizontalLineToRelative(13.4f)
                arcToRelative(6.73f, 6.73f, 0f, false, false, -6.68f, -6f)
                arcToRelative(6.77f, 6.77f, 0f, false, false, -6.73f, 6f)
                close()
                moveTo(4f, 15f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(-0.5f, 2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ServiceBell24!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceBell24: ImageVector? = null
