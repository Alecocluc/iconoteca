package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleLink48: ImageVector
    get() {
        if (_PeopleLink48 != null) {
            return _PeopleLink48!!
        }
        _PeopleLink48 = ImageVector.Builder(
            name = "PeopleLink48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(16f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(14.5f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineToRelative(1.3f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 0.03f, 0.42f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.7f, 4.16f)
                curveTo(6.47f, 38.95f, 9.82f, 41f, 16f, 41f)
                curveToRelative(3.35f, 0f, 5.87f, -0.6f, 7.75f, -1.53f)
                arcToRelative(8.24f, 8.24f, 0f, false, true, -1.63f, -2f)
                arcTo(15.8f, 15.8f, 0f, false, true, 16f, 38.5f)
                curveToRelative(-5.57f, 0f, -8.1f, -1.82f, -9.29f, -3.38f)
                arcToRelative(6.19f, 6.19f, 0f, false, true, -1.21f, -3.13f)
                verticalLineToRelative(-1.24f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.12f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, 1.9f, -2.5f)
                horizontalLineTo(6.76f)
                close()
                moveTo(23f, 33.25f)
                curveTo(23f, 29.8f, 25.8f, 27f, 29.25f, 27f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 23f, 33.25f)
                close()
                moveToRelative(22f, 0f)
                curveTo(45f, 29.8f, 42.2f, 27f, 38.75f, 27f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(3.45f, 0f, 6.25f, -2.8f, 6.25f, -6.25f)
                close()
                moveToRelative(-17f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _PeopleLink48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLink48: ImageVector? = null
