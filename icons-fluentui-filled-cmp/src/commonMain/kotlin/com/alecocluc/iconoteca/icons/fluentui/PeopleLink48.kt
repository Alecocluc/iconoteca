package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleLink48: ImageVector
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
                moveTo(16f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(18f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineTo(32f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                curveToRelative(3.4f, 0f, 5.9f, -0.61f, 7.76f, -1.52f)
                arcTo(8.34f, 8.34f, 0f, false, true, 21f, 33.25f)
                curveToRelative(0f, -2.5f, 1.08f, -4.74f, 2.78f, -6.25f)
                horizontalLineTo(6.75f)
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
