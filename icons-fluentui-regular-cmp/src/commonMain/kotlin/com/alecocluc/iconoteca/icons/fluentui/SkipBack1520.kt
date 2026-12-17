package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SkipBack1520: ImageVector
    get() {
        if (_SkipBack1520 != null) {
            return _SkipBack1520!!
        }
        _SkipBack1520 = ImageVector.Builder(
            name = "SkipBack1520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(7f, 7f, 0f, false, false, -5.75f, 3f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.2f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, 13.08f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.89f, 0.46f)
                arcTo(7f, 7f, 0f, false, false, 10f, 4f)
                close()
                moveToRelative(4.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2.3f)
                lineToRelative(-0.13f, 1f)
                horizontalLineToRelative(0.93f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -2.17f, 3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, -0.5f)
                arcTo(1.5f, 1.5f, 0f, true, false, 12.5f, 13f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.56f)
                lineToRelative(0.26f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.44f)
                horizontalLineTo(14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(-6.76f, -0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.26f, 0.44f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5.07f)
                lineToRelative(-0.72f, 0.49f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.56f, -0.84f)
                lineToRelative(1.5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, -0.02f)
                close()
            }
        }.build()
        return _SkipBack1520!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack1520: ImageVector? = null
