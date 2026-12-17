package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleQueue28: ImageVector
    get() {
        if (_PeopleQueue28 != null) {
            return _PeopleQueue28!!
        }
        _PeopleQueue28 = ImageVector.Builder(
            name = "PeopleQueue28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6.75f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.5f, 0f)
                close()
                moveToRelative(-7f, 5.25f)
                curveTo(4.01f, 12f, 3f, 13f, 3f, 14.25f)
                verticalLineToRelative(5.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(14f, 10.5f)
                curveToRelative(-0.72f, 0f, -1.4f, -0.2f, -1.98f, -0.56f)
                arcToRelative(4.73f, 4.73f, 0f, false, false, 0f, -6.38f)
                arcTo(3.75f, 3.75f, 0f, true, true, 14f, 10.5f)
                close()
                moveToRelative(1f, 3.75f)
                curveToRelative(0f, -0.87f, -0.34f, -1.67f, -0.9f, -2.25f)
                horizontalLineToRelative(3.15f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -7.16f, 5.25f)
                arcTo(6.5f, 6.5f, 0f, false, false, 15f, 19.5f)
                verticalLineToRelative(-5.25f)
                close()
                moveToRelative(2.52f, -4.31f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, -6.37f)
                arcToRelative(4.73f, 4.73f, 0f, false, true, 0f, 6.37f)
                close()
                moveToRelative(0.32f, 14.8f)
                arcTo(5.5f, 5.5f, 0f, false, false, 25f, 19.5f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(19.6f)
                curveToRelative(0.56f, 0.58f, 0.9f, 1.38f, 0.9f, 2.25f)
                verticalLineToRelative(5.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -2.66f, 5.24f)
                close()
            }
        }.build()
        return _PeopleQueue28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleQueue28: ImageVector? = null
