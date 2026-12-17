package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleProhibited16: ImageVector
    get() {
        if (_PeopleProhibited16 != null) {
            return _PeopleProhibited16!!
        }
        _PeopleProhibited16 = ImageVector.Builder(
            name = "PeopleProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2.1f, 7.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveTo(11.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.1f, -0.7f)
                close()
                moveTo(7.26f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -1.08f, 4.9f)
                curveToRelative(-0.38f, 0.07f, -0.77f, 0.1f, -1.18f, 0.1f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 11.73f, 0.5f, 10.97f, 0.5f, 10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.76f)
                close()
                moveTo(5f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.5f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.67f, 3.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.34f, 0f)
                arcTo(2.24f, 2.24f, 0f, false, true, 11.5f, 2.5f)
                close()
            }
        }.build()
        return _PeopleProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleProhibited16: ImageVector? = null
