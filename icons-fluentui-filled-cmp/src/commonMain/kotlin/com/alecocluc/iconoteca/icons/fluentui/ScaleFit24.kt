package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScaleFit24: ImageVector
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
                moveTo(4.25f, 4f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(22f, 5.01f, 21f, 4f, 19.75f, 4f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(3.74f, 5.44f)
                curveToRelative(0.32f, 0.27f, 0.35f, 0.74f, 0.07f, 1.05f)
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
                moveToRelative(7.96f, 1.05f)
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
            }
        }.build()
        return _ScaleFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ScaleFit24: ImageVector? = null
