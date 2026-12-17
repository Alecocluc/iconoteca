package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Open28: ImageVector
    get() {
        if (_Open28 != null) {
            return _Open28!!
        }
        _Open28 = ImageVector.Builder(
            name = "Open28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.5f, 7.25f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                curveTo(25f, 23.1f, 23.1f, 25f, 20.75f, 25f)
                horizontalLineTo(7.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 20.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 4.9f, 4.9f, 3f, 7.25f, 3f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(8.25f, -0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(-6.22f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(6.22f, -6.22f)
                horizontalLineToRelative(-6.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Open28!!
    }

@Suppress("ObjectPropertyName")
private var _Open28: ImageVector? = null
