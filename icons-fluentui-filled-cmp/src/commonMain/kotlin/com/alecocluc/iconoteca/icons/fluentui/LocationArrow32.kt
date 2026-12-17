package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrow32: ImageVector
    get() {
        if (_LocationArrow32 != null) {
            return _LocationArrow32!!
        }
        _LocationArrow32 = ImageVector.Builder(
            name = "LocationArrow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.28f, 3.14f)
                arcToRelative(2f, 2f, 0f, false, true, 2.58f, 2.58f)
                lineToRelative(-8.46f, 22f)
                arcToRelative(2f, 2f, 0f, false, true, -3.8f, -0.21f)
                lineToRelative(-2.37f, -9.02f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, -0.72f)
                lineTo(4.49f, 15.4f)
                arcToRelative(2f, 2f, 0f, false, true, -0.2f, -3.8f)
                lineToRelative(21.99f, -8.46f)
                close()
            }
        }.build()
        return _LocationArrow32!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow32: ImageVector? = null
