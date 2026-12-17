package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleQueue32: ImageVector
    get() {
        if (_PeopleQueue32 != null) {
            return _PeopleQueue32!!
        }
        _PeopleQueue32 = ImageVector.Builder(
            name = "PeopleQueue32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 11.5f)
                curveToRelative(-0.76f, 0f, -1.48f, -0.2f, -2.1f, -0.55f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, -7.4f)
                arcTo(4.25f, 4.25f, 0f, true, true, 16f, 11.5f)
                close()
                moveToRelative(1.5f, 4f)
                curveToRelative(0f, -0.95f, -0.33f, -1.82f, -0.88f, -2.5f)
                horizontalLineTo(20f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(7f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -8.08f, 6.3f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, 3.08f, -6.3f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(5f, -4f)
                curveToRelative(-0.76f, 0f, -1.48f, -0.2f, -2.1f, -0.55f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, -7.4f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, 2.1f, 7.95f)
                close()
                moveToRelative(1.5f, 4f)
                curveToRelative(0f, -0.95f, -0.33f, -1.82f, -0.88f, -2.5f)
                horizontalLineToRelative(3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(7f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -8.08f, 6.3f)
                arcTo(7.99f, 7.99f, 0f, false, false, 24f, 22.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(5.5f, 13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 15.5f)
                verticalLineToRelative(7f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 13f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(4f, -1.5f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 0f, -8.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, 8.5f)
                close()
            }
        }.build()
        return _PeopleQueue32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleQueue32: ImageVector? = null
