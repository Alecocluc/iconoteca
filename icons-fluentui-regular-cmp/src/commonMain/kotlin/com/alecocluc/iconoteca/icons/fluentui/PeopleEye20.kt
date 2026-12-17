package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleEye20: ImageVector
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
                moveTo(6.75f, 3.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveTo(3.5f, 5.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveToRelative(8.1f, 5.04f)
                arcTo(2f, 2f, 0f, false, false, 10f, 10f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(12.08f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 0.01f, 0.18f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 0.67f, 1.8f)
                curveTo(2.88f, 15.09f, 4.24f, 16f, 6.75f, 16f)
                curveToRelative(1f, 0f, 1.82f, -0.15f, 2.49f, -0.39f)
                arcToRelative(3.09f, 3.09f, 0f, false, true, -0.24f, -0.98f)
                curveToRelative(-0.56f, 0.22f, -1.3f, 0.37f, -2.25f, 0.37f)
                curveToRelative(-2.24f, 0f, -3.26f, -0.8f, -3.74f, -1.5f)
                arcToRelative(2.95f, 2.95f, 0f, false, true, -0.5f, -1.42f)
                lineToRelative(-0.01f, -0.02f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, 0.36f)
                curveToRelative(0.25f, -0.2f, 0.52f, -0.4f, 0.82f, -0.57f)
                close()
                moveTo(14.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(12f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(2.5f, 4.5f)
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
