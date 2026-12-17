package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow32: ImageVector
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
                moveTo(28.86f, 5.72f)
                arcToRelative(2f, 2f, 0f, false, false, -2.58f, -2.58f)
                lineToRelative(-22f, 8.46f)
                arcToRelative(2f, 2f, 0f, false, false, 0.21f, 3.8f)
                lineToRelative(9.03f, 2.37f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.72f)
                lineToRelative(2.38f, 9.02f)
                arcToRelative(2f, 2f, 0f, false, false, 3.8f, 0.2f)
                lineToRelative(8.46f, -21.99f)
                close()
                moveTo(27f, 5f)
                lineToRelative(-8.46f, 22f)
                lineToRelative(-2.38f, -9.02f)
                arcToRelative(3f, 3f, 0f, false, false, -2.14f, -2.14f)
                lineTo(5f, 13.46f)
                lineTo(27f, 5f)
                close()
            }
        }.build()
        return _LocationArrow32!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow32: ImageVector? = null
