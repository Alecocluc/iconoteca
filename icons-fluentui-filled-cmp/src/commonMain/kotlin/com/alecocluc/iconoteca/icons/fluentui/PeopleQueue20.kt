package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleQueue20: ImageVector
    get() {
        if (_PeopleQueue20 != null) {
            return _PeopleQueue20!!
        }
        _PeopleQueue20 = ImageVector.Builder(
            name = "PeopleQueue20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 5.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveTo(4f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5.75f, -2.75f)
                curveToRelative(0f, 0.65f, -0.2f, 1.26f, -0.52f, 1.76f)
                arcToRelative(2f, 2f, 0f, false, true, 1.08f, 0.48f)
                lineToRelative(0.19f, 0.01f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.31f, -4.08f)
                curveToRelative(0.35f, 0.52f, 0.56f, 1.15f, 0.56f, 1.83f)
                close()
                moveToRelative(-0.25f, 11.6f)
                arcTo(4.49f, 4.49f, 0f, false, false, 11f, 13.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -1f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.5f, 3.35f)
                close()
                moveToRelative(4.25f, -11.6f)
                curveToRelative(0f, 0.65f, -0.2f, 1.26f, -0.52f, 1.76f)
                arcToRelative(2f, 2f, 0f, false, true, 1.08f, 0.48f)
                lineToRelative(0.19f, 0.01f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.31f, -4.08f)
                curveToRelative(0.35f, 0.52f, 0.56f, 1.15f, 0.56f, 1.83f)
                close()
                moveToRelative(-0.25f, 11.6f)
                arcTo(4.49f, 4.49f, 0f, false, false, 15f, 13.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -1f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.5f, 3.35f)
                close()
            }
        }.build()
        return _PeopleQueue20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleQueue20: ImageVector? = null
