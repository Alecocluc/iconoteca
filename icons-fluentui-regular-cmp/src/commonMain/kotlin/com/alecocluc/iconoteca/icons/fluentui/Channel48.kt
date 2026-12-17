package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Channel48: ImageVector
    get() {
        if (_Channel48 != null) {
            return _Channel48!!
        }
        _Channel48 = ImageVector.Builder(
            name = "Channel48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.19f, 10.72f)
                arcTo(6.25f, 6.25f, 0f, false, true, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(18.21f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, 2.5f, 0.16f)
                verticalLineToRelative(17.38f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-1.53f, 0f, -2.84f, 0.91f, -3.43f, 2.22f)
                arcToRelative(4f, 4f, 0f, false, false, -2.63f, 0f)
                close()
                moveTo(6f, 12.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 3f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3f, -4f)
                close()
                moveTo(17.25f, 19f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
                moveTo(16f, 27.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _Channel48!!
    }

@Suppress("ObjectPropertyName")
private var _Channel48: ImageVector? = null
