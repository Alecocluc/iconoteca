package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleLink20: ImageVector
    get() {
        if (_PeopleLink20 != null) {
            return _PeopleLink20!!
        }
        _PeopleLink20 = ImageVector.Builder(
            name = "PeopleLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 10f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
                moveTo(17f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-8f, 6f)
                curveToRelative(0f, -0.98f, 0.4f, -1.86f, 1.05f, -2.5f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                reflectiveCurveToRelative(0f, 4f, 5.25f, 4f)
                curveToRelative(1.57f, 0f, 2.68f, -0.36f, 3.45f, -0.86f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 13.5f)
                close()
                moveToRelative(3.5f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PeopleLink20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLink20: ImageVector? = null
