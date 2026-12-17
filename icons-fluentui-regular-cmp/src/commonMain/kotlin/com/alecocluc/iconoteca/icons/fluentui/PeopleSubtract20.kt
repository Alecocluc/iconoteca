package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleSubtract20: ImageVector
    get() {
        if (_PeopleSubtract20 != null) {
            return _PeopleSubtract20!!
        }
        _PeopleSubtract20 = ImageVector.Builder(
            name = "PeopleSubtract20",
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
                moveToRelative(0f, 4.25f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, 2.26f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 0.67f, 1.8f)
                curveTo(2.88f, 15.09f, 4.24f, 16f, 6.75f, 16f)
                curveToRelative(0.95f, 0f, 1.73f, -0.13f, 2.37f, -0.35f)
                arcTo(5.51f, 5.51f, 0f, false, true, 9f, 14.63f)
                curveToRelative(-0.56f, 0.22f, -1.3f, 0.37f, -2.25f, 0.37f)
                curveToRelative(-2.24f, 0f, -3.26f, -0.8f, -3.74f, -1.5f)
                arcTo(2.95f, 2.95f, 0f, false, true, 2.5f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.23f, 0.03f)
                curveToRelative(0.23f, -0.28f, 0.49f, -0.54f, 0.76f, -0.77f)
                arcTo(2f, 2f, 0f, false, false, 10f, 10f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(11f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(12f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(12f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PeopleSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSubtract20: ImageVector? = null
