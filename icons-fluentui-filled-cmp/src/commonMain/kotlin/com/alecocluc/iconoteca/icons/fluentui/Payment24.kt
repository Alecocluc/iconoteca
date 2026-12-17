package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Payment24: ImageVector
    get() {
        if (_Payment24 != null) {
            return _Payment24!!
        }
        _Payment24 = ImageVector.Builder(
            name = "Payment24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(20f)
                verticalLineTo(8.25f)
                curveTo(22f, 6.45f, 20.54f, 5f, 18.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(22f, 11f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.75f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(11f)
                close()
                moveToRelative(-6.25f, 3.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _Payment24!!
    }

@Suppress("ObjectPropertyName")
private var _Payment24: ImageVector? = null
