package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleList16: ImageVector
    get() {
        if (_PeopleList16 != null) {
            return _PeopleList16!!
        }
        _PeopleList16 = ImageVector.Builder(
            name = "PeopleList16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 0.56f, 0.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.02f, 0.92f)
                horizontalLineTo(2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 0.5f, 0.3f, 1f, 0.93f, 1.38f)
                curveToRelative(0.63f, 0.38f, 1.54f, 0.62f, 2.57f, 0.62f)
                curveToRelative(1.03f, 0f, 1.94f, -0.24f, 2.57f, -0.63f)
                curveToRelative(0.2f, -0.12f, 0.37f, -0.26f, 0.5f, -0.4f)
                curveToRelative(0.07f, 0.2f, 0.18f, 0.38f, 0.31f, 0.53f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.77f)
                curveTo(7.2f, 13.74f, 6.14f, 14f, 5f, 14f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 12.73f, 0.5f, 11.97f, 0.5f, 11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveTo(5f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(7.23f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.02f, 2.25f)
                verticalLineToRelative(0.23f)
                arcTo(2.25f, 2.25f, 0f, false, true, 12.01f, 8f)
                horizontalLineToRelative(-0.04f)
                lineToRelative(-0.2f, -0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.02f, -2.01f)
                lineToRelative(-0.01f, -0.23f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.23f)
                close()
                moveToRelative(-0.23f, 1f)
                arcTo(1.25f, 1.25f, 0f, true, false, 12f, 7f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(-7f, -1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 5f, 7f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _PeopleList16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList16: ImageVector? = null
