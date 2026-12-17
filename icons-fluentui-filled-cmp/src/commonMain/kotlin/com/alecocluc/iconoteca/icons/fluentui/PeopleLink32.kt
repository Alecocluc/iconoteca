package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleLink32: ImageVector
    get() {
        if (_PeopleLink32 != null) {
            return _PeopleLink32!!
        }
        _PeopleLink32 = ImageVector.Builder(
            name = "PeopleLink32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveTo(23f, 16f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 27f, 10.5f, 27f)
                curveToRelative(2.03f, 0f, 3.57f, -0.33f, 4.75f, -0.84f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 0.78f, -8.16f)
                horizontalLineTo(5f)
                close()
                moveToRelative(16.5f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(20f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(20f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(-5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PeopleLink32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLink32: ImageVector? = null
