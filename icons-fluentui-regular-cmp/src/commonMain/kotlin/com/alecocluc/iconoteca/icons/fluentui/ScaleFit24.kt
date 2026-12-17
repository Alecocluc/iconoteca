package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScaleFit24: ImageVector
    get() {
        if (_ScaleFit24 != null) {
            return _ScaleFit24!!
        }
        _ScaleFit24 = ImageVector.Builder(
            name = "ScaleFit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9.44f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.74f, 0.06f, 1.05f)
                lineToRelative(-0.66f, 0.76f)
                horizontalLineToRelative(2.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.4f)
                lineToRelative(0.66f, 0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 0.98f)
                lineToRelative(-1.75f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.98f)
                lineToRelative(1.75f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.07f)
                close()
                moveToRelative(7.95f, 1.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, -0.98f)
                lineToRelative(1.75f, 2f)
                curveToRelative(0.25f, 0.28f, 0.25f, 0.7f, 0f, 0.98f)
                lineToRelative(-1.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.66f, -0.76f)
                horizontalLineToRelative(-2.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.86f)
                lineToRelative(-0.66f, -0.76f)
                close()
                moveTo(2f, 6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.25f)
                close()
            }
        }.build()
        return _ScaleFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ScaleFit24: ImageVector? = null
