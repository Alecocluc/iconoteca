package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeSplit48: ImageVector
    get() {
        if (_HomeSplit48 != null) {
            return _HomeSplit48!!
        }
        _HomeSplit48 = ImageVector.Builder(
            name = "HomeSplit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.37f, 5.85f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -4.74f, 0f)
                lineTo(8.38f, 16.67f)
                arcTo(3.75f, 3.75f, 0f, false, false, 7f, 19.57f)
                verticalLineToRelative(19.68f)
                arcTo(3.75f, 3.75f, 0f, false, false, 10.75f, 43f)
                horizontalLineToRelative(26.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 41f, 39.25f)
                verticalLineTo(19.57f)
                curveToRelative(0f, -1.12f, -0.5f, -2.19f, -1.38f, -2.9f)
                lineTo(26.37f, 5.85f)
                close()
                moveToRelative(-1.12f, 7.4f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                close()
                moveTo(24f, 22f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(1.25f, 11.25f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                close()
            }
        }.build()
        return _HomeSplit48!!
    }

@Suppress("ObjectPropertyName")
private var _HomeSplit48: ImageVector? = null
