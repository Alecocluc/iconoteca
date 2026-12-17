package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleList32: ImageVector
    get() {
        if (_PeopleList32 != null) {
            return _PeopleList32!!
        }
        _PeopleList32 = ImageVector.Builder(
            name = "PeopleList32",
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
                curveToRelative(1.66f, 0f, 3f, -0.22f, 4.07f, -0.58f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.8f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(-1f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _PeopleList32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList32: ImageVector? = null
