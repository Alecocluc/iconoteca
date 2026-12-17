package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleEye20: ImageVector
    get() {
        if (_PeopleEye20 != null) {
            return _PeopleEye20!!
        }
        _PeopleEye20 = ImageVector.Builder(
            name = "PeopleEye20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.5f, 0f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-11f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                reflectiveCurveToRelative(0f, 4f, 5.25f, 4f)
                curveToRelative(1.01f, 0f, 1.83f, -0.15f, 2.49f, -0.39f)
                arcTo(2.98f, 2.98f, 0f, false, true, 9f, 14.5f)
                curveToRelative(0f, -0.52f, 0.18f, -1.05f, 0.43f, -1.52f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, 2.16f, -2.2f)
                arcTo(2f, 2f, 0f, false, false, 10f, 10f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(11f, 1f)
                curveToRelative(-2.76f, 0f, -4.5f, 2.32f, -4.5f, 3.5f)
                curveToRelative(0f, 1.2f, 1.74f, 3.5f, 4.5f, 3.5f)
                reflectiveCurveToRelative(4.5f, -2.32f, 4.5f, -3.5f)
                curveToRelative(0f, -1.2f, -1.74f, -3.5f, -4.5f, -3.5f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(1.5f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _PeopleEye20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEye20: ImageVector? = null
