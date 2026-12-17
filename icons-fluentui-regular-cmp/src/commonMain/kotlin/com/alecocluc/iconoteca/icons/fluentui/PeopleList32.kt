package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleList32: ImageVector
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
                moveTo(7f, 10.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(10.5f, 5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(21f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(2f, 21f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.28f)
                curveToRelative(0.02f, 0.1f, 0.04f, 0.23f, 0.09f, 0.4f)
                curveToRelative(0.09f, 0.36f, 0.27f, 0.83f, 0.64f, 1.3f)
                curveToRelative(0.7f, 0.9f, 2.25f, 2.02f, 5.77f, 2.02f)
                curveToRelative(2f, 0f, 3.35f, -0.36f, 4.29f, -0.83f)
                curveToRelative(0.17f, 0.32f, 0.42f, 0.6f, 0.71f, 0.83f)
                curveToRelative(-0.46f, 0.34f, -0.8f, 0.84f, -0.93f, 1.42f)
                curveToRelative(-1.09f, 0.36f, -2.43f, 0.58f, -4.07f, 0.58f)
                curveToRelative(-3.98f, 0f, -6.18f, -1.29f, -7.35f, -2.8f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, -1.13f, -2.7f)
                arcTo(4.49f, 4.49f, 0f, false, true, 2f, 21f)
                close()
                moveToRelative(15f, -3f)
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
