package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ServiceBell24: ImageVector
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
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1.24f)
                arcToRelative(8.24f, 8.24f, 0f, false, true, 6.25f, 8f)
                curveToRelative(0f, 0.42f, -0.34f, 0.76f, -0.75f, 0.76f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -3.86f, 2.67f, -7.1f, 6.25f, -8f)
                verticalLineTo(4f)
                close()
                moveToRelative(3.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(1.25f, 0f, 2.14f, 0.62f, 2.89f, 1.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.22f, -0.86f)
                arcToRelative(4.87f, 4.87f, 0f, false, false, -4.11f, -2.32f)
                close()
                moveTo(2f, 17f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
        }.build()
        return _ServiceBell24!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceBell24: ImageVector? = null
