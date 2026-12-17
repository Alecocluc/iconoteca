package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSync20: ImageVector
    get() {
        if (_PeopleSync20 != null) {
            return _PeopleSync20!!
        }
        _PeopleSync20 = ImageVector.Builder(
            name = "PeopleSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 9f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
                moveTo(17f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-8f, 8f)
                curveToRelative(0f, -1.7f, 0.78f, -3.23f, 2f, -4.24f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -0.26f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                reflectiveCurveToRelative(0f, 4f, 5.25f, 4f)
                curveToRelative(0.95f, 0f, 1.73f, -0.13f, 2.37f, -0.35f)
                arcTo(5.52f, 5.52f, 0f, false, true, 9f, 14.5f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, -0.94f, -0.25f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcToRelative(3f, 3f, 0f, false, true, 3.62f, -0.48f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcToRelative(3f, 3f, 0f, false, true, -2.62f, -0.18f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, 0.94f, 0.25f)
                arcToRelative(2f, 2f, 0f, false, false, 1.44f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _PeopleSync20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSync20: ImageVector? = null
