package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelShare28: ImageVector
    get() {
        if (_ChannelShare28 != null) {
            return _ChannelShare28!!
        }
        _ChannelShare28 = ImageVector.Builder(
            name = "ChannelShare28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 18f)
                horizontalLineToRelative(7.42f)
                arcToRelative(3f, 3f, 0f, true, false, -0.13f, -1.5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.25f, 3f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(7.08f, 7f)
                arcToRelative(3f, 3f, 0f, true, false, 0.13f, 1.5f)
                horizontalLineToRelative(7.29f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 13.75f, 25f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 10f)
                horizontalLineToRelative(-7.42f)
                close()
            }
        }.build()
        return _ChannelShare28!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelShare28: ImageVector? = null
