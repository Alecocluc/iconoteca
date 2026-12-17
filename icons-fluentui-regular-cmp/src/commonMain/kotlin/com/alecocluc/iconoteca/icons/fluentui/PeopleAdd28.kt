package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleAdd28: ImageVector
    get() {
        if (_PeopleAdd28 != null) {
            return _PeopleAdd28!!
        }
        _PeopleAdd28 = ImageVector.Builder(
            name = "PeopleAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(-3f, 4.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(20f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-2f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(4.25f, 15f)
                curveTo(3.01f, 15f, 2f, 16f, 2f, 17.25f)
                verticalLineToRelative(0.53f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 0.02f, 0.24f)
                arcTo(5.09f, 5.09f, 0f, false, false, 3f, 20.45f)
                curveTo(4f, 21.8f, 5.93f, 23f, 9.5f, 23f)
                curveToRelative(1.53f, 0f, 2.76f, -0.22f, 3.75f, -0.58f)
                curveToRelative(-0.13f, -0.5f, -0.21f, -1f, -0.24f, -1.52f)
                curveToRelative(-0.84f, 0.35f, -1.97f, 0.6f, -3.51f, 0.6f)
                curveToRelative(-3.2f, 0f, -4.63f, -1.05f, -5.3f, -1.95f)
                arcToRelative(3.59f, 3.59f, 0f, false, true, -0.7f, -1.79f)
                verticalLineToRelative(-0.51f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.9f)
                curveToRelative(0.33f, -0.52f, 0.73f, -1f, 1.17f, -1.43f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -0.57f, -0.07f)
                horizontalLineTo(4.25f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PeopleAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleAdd28: ImageVector? = null
