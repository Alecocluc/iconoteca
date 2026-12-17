package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games24: ImageVector
    get() {
        if (_Games24 != null) {
            return _Games24!!
        }
        _Games24 = ImageVector.Builder(
            name = "Games24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5f)
                arcToRelative(7f, 7f, 0f, false, true, 0.24f, 14f)
                horizontalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, true, -0.24f, -14f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(9f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.22f, 11f)
                horizontalLineTo(15f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.22f, -11f)
                horizontalLineTo(15f)
                close()
                moveTo(8f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6.75f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(2f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Games24!!
    }

@Suppress("ObjectPropertyName")
private var _Games24: ImageVector? = null
