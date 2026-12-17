package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleInterwoven32: ImageVector
    get() {
        if (_PeopleInterwoven32 != null) {
            return _PeopleInterwoven32!!
        }
        _PeopleInterwoven32 = ImageVector.Builder(
            name = "PeopleInterwoven32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.81f, 14.42f)
                curveToRelative(3.01f, 0f, 4.92f, 2.7f, 7.27f, 3.66f)
                curveToRelative(0.33f, 0.13f, 0.48f, 0.53f, 0.28f, 0.82f)
                lineToRelative(-5.62f, 8.11f)
                arcToRelative(2.3f, 2.3f, 0f, false, true, -3.67f, 0.15f)
                lineToRelative(-4.72f, -5.77f)
                arcToRelative(0.97f, 0.97f, 0f, false, true, -0.11f, -1.08f)
                curveToRelative(1.33f, -2.4f, 3.9f, -5.89f, 6.57f, -5.89f)
                close()
                moveToRelative(12.39f, 0.98f)
                arcToRelative(2.3f, 2.3f, 0f, false, true, 3.66f, -0.15f)
                lineToRelative(4.73f, 5.77f)
                curveToRelative(0.25f, 0.3f, 0.3f, 0.73f, 0.1f, 1.08f)
                curveToRelative(-1.33f, 2.4f, -3.9f, 5.89f, -6.57f, 5.89f)
                curveToRelative(-3f, 0f, -4.92f, -2.7f, -7.27f, -3.66f)
                curveToRelative(-0.33f, -0.13f, -0.48f, -0.53f, -0.28f, -0.82f)
                lineToRelative(5.63f, -8.11f)
                close()
                moveTo(9.5f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
            }
        }.build()
        return _PeopleInterwoven32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleInterwoven32: ImageVector? = null
