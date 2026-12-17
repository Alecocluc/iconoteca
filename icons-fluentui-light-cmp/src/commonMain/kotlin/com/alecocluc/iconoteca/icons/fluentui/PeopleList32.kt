package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PeopleList32: ImageVector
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
                moveTo(10.5f, 5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(23f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 1.12f, 0.42f, 2.63f, 1.72f, 3.86f)
                curveTo(5.02f, 26.1f, 7.16f, 27f, 10.5f, 27f)
                curveToRelative(1.63f, 0f, 2.97f, -0.21f, 4.07f, -0.58f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 25f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -0.05f, -0.04f)
                curveToRelative(-1.12f, 0.61f, -2.7f, 1.04f, -4.95f, 1.04f)
                curveToRelative(-3.16f, 0f, -5.02f, -0.85f, -6.1f, -1.86f)
                arcTo(4.37f, 4.37f, 0f, false, true, 3f, 21f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0f, -0.36f, 0.07f, -0.7f, 0.2f, -1f)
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
