package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationPlay16: ImageVector
    get() {
        if (_NavigationPlay16 != null) {
            return _NavigationPlay16!!
        }
        _NavigationPlay16 = ImageVector.Builder(
            name = "NavigationPlay16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-5.48f, 5f)
                curveToRelative(0.05f, 0.52f, 0.17f, 1.03f, 0.36f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.27f)
                close()
                moveToRelative(4.74f, -2.43f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 9f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.38f, 0.42f, 0.62f, 0.76f, 0.42f)
                lineToRelative(2.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.85f)
                lineToRelative(-2.5f, -1.5f)
                close()
                moveTo(7.26f, 7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.88f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(5.99f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _NavigationPlay16!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationPlay16: ImageVector? = null
