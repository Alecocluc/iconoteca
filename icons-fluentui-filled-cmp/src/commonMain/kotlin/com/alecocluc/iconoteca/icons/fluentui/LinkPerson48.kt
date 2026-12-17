package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkPerson48: ImageVector
    get() {
        if (_LinkPerson48 != null) {
            return _LinkPerson48!!
        }
        _LinkPerson48 = ImageVector.Builder(
            name = "LinkPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 19.46f)
                arcTo(10.75f, 10.75f, 0f, false, false, 33.25f, 9f)
                horizontalLineToRelative(-4.64f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.14f, 3.5f)
                horizontalLineToRelative(4.74f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 7.01f, 7.25f)
                verticalLineToRelative(0.74f)
                arcToRelative(7.21f, 7.21f, 0f, false, true, -0.89f, 3.24f)
                arcToRelative(7f, 7f, 0f, false, true, 2.07f, 3.19f)
                arcTo(10.7f, 10.7f, 0f, false, false, 44f, 20.25f)
                verticalLineToRelative(-0.79f)
                close()
                moveToRelative(-23f, -8.71f)
                curveTo(21f, 9.78f, 20.22f, 9f, 19.25f, 9f)
                horizontalLineToRelative(-4.79f)
                curveTo(8.66f, 9.16f, 4f, 13.9f, 4f, 19.75f)
                verticalLineToRelative(0.79f)
                curveTo(4.16f, 26.34f, 8.9f, 31f, 14.75f, 31f)
                horizontalLineToRelative(4.64f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.14f, -3.5f)
                horizontalLineToRelative(-4.74f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -7.01f, -7.25f)
                verticalLineToRelative(-0.74f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 7.25f, -7.01f)
                horizontalLineToRelative(4.64f)
                curveToRelative(0.9f, -0.08f, 1.61f, -0.83f, 1.61f, -1.75f)
                close()
                moveToRelative(13f, 7.5f)
                horizontalLineTo(13.86f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.14f, 3.5f)
                horizontalLineToRelative(20.14f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.14f, -3.5f)
                close()
                moveTo(40f, 29f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(4f, 10.5f)
                curveToRelative(0f, 3.5f, -3.15f, 6.5f, -9f, 6.5f)
                reflectiveCurveToRelative(-9f, -3f, -9f, -6.5f)
                verticalLineTo(39f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _LinkPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson48: ImageVector? = null
