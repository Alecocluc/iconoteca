package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHover48: ImageVector
    get() {
        if (_CursorHover48 != null) {
            return _CursorHover48!!
        }
        _CursorHover48 = ImageVector.Builder(
            name = "CursorHover48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 9.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineToRelative(18.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-13.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.55f, -2.3f)
                lineToRelative(15.5f, 15.5f)
                curveToRelative(0.1f, 0.1f, 0.18f, 0.2f, 0.26f, 0.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.44f, -3.5f)
                verticalLineToRelative(-18.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineTo(8.75f)
                close()
                moveToRelative(13.38f, 11.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, 0.88f)
                verticalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.29f, 0.7f)
                lineToRelative(4.96f, -7.33f)
                curveToRelative(0.17f, -0.27f, 0.5f, -0.39f, 0.8f, -0.3f)
                lineToRelative(8.39f, 2.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.2f, -2.1f)
                lineToRelative(-15.5f, -15.5f)
                close()
            }
        }.build()
        return _CursorHover48!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover48: ImageVector? = null
