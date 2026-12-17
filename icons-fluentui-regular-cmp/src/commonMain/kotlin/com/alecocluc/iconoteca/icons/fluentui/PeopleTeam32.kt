package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleTeam32: ImageVector
    get() {
        if (_PeopleTeam32 != null) {
            return _PeopleTeam32!!
        }
        _PeopleTeam32 = ImageVector.Builder(
            name = "PeopleTeam32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13.5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(22f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(-17f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(6.5f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(2.15f, 20.5f)
                arcTo(3f, 3f, 0f, false, true, 4f, 22f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.03f)
                curveToRelative(0.1f, -0.75f, 0.4f, -1.44f, 0.85f, -2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 15.5f)
                verticalLineTo(22f)
                arcToRelative(5f, 5f, 0f, false, false, 7.33f, 4.43f)
                curveToRelative(-0.31f, -0.6f, -0.54f, -1.25f, -0.68f, -1.92f)
                close()
                moveToRelative(14.02f, 1.93f)
                arcTo(5f, 5f, 0f, false, false, 30f, 22f)
                verticalLineToRelative(-6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-4.88f)
                curveToRelative(0.45f, 0.56f, 0.76f, 1.25f, 0.85f, 2f)
                horizontalLineToRelative(4.03f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(22f)
                arcToRelative(3f, 3f, 0f, false, true, -4.65f, 2.5f)
                arcToRelative(7.45f, 7.45f, 0f, false, true, -0.68f, 1.93f)
                close()
                moveTo(12.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(23f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(23f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _PeopleTeam32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam32: ImageVector? = null
