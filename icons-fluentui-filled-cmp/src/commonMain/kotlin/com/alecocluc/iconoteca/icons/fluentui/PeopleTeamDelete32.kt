package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeamDelete32: ImageVector
    get() {
        if (_PeopleTeamDelete32 != null) {
            return _PeopleTeamDelete32!!
        }
        _PeopleTeamDelete32 = ImageVector.Builder(
            name = "PeopleTeamDelete32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(-6f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(19f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(9.38f, 13f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.88f, 2.5f)
                verticalLineTo(23f)
                curveToRelative(0f, 1.23f, 0.3f, 2.4f, 0.83f, 3.43f)
                arcTo(5f, 5f, 0f, false, true, 2f, 22f)
                verticalLineToRelative(-6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 13f)
                horizontalLineToRelative(4.88f)
                close()
                moveTo(14f, 23f)
                arcToRelative(9f, 9f, 0f, false, true, 7.58f, -8.89f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 13f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(23f)
                arcToRelative(6f, 6f, 0f, false, false, 6.29f, 6f)
                arcTo(8.97f, 8.97f, 0f, false, true, 14f, 23f)
                close()
                moveToRelative(8.62f, -10f)
                arcToRelative(4f, 4f, 0f, false, true, 0.59f, 1f)
                arcTo(8.98f, 8.98f, 0f, false, true, 30f, 17.34f)
                verticalLineTo(15.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-4.88f)
                close()
                moveToRelative(0.38f, 2.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(2.72f, 3.72f)
                lineTo(23f, 21.94f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(21.94f, 23f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(23f, 24.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(24.06f, 23f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
            }
        }.build()
        return _PeopleTeamDelete32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeamDelete32: ImageVector? = null
