package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleInterwoven24: ImageVector
    get() {
        if (_PeopleInterwoven24 != null) {
            return _PeopleInterwoven24!!
        }
        _PeopleInterwoven24 = ImageVector.Builder(
            name = "PeopleInterwoven24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.6f, 11f)
                curveToRelative(2.26f, 0f, 3.7f, 2.01f, 5.46f, 2.73f)
                curveToRelative(0.25f, 0.1f, 0.36f, 0.4f, 0.21f, 0.62f)
                lineToRelative(-4.22f, 6.09f)
                curveToRelative(-0.65f, 0.94f, -2.02f, 1f, -2.75f, 0.1f)
                lineToRelative(-3.54f, -4.32f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.08f, -0.8f)
                curveTo(2.68f, 13.6f, 4.6f, 11f, 6.6f, 11f)
                close()
                moveToRelative(9.3f, 0.73f)
                curveToRelative(0.65f, -0.94f, 2.02f, -1f, 2.75f, -0.11f)
                lineToRelative(3.54f, 4.32f)
                curveToRelative(0.19f, 0.23f, 0.22f, 0.55f, 0.08f, 0.81f)
                curveToRelative(-1f, 1.81f, -2.93f, 4.42f, -4.93f, 4.42f)
                curveToRelative(-2.26f, 0f, -3.69f, -2.02f, -5.45f, -2.74f)
                curveToRelative(-0.25f, -0.1f, -0.36f, -0.4f, -0.21f, -0.62f)
                lineToRelative(4.22f, -6.08f)
                close()
                moveTo(7f, 3f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _PeopleInterwoven24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleInterwoven24: ImageVector? = null
