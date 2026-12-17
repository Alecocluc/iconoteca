package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSearch24: ImageVector
    get() {
        if (_PeopleSearch24 != null) {
            return _PeopleSearch24!!
        }
        _PeopleSearch24 = ImageVector.Builder(
            name = "PeopleSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9f, 14f)
                horizontalLineToRelative(7.85f)
                curveTo(21f, 14f, 22f, 15f, 22f, 16.25f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 1.1f, -0.47f, 2.14f, -1.3f, 2.85f)
                curveToRelative(-1.57f, 1.34f, -3.81f, 2f, -6.7f, 2f)
                horizontalLineToRelative(-0.18f)
                curveToRelative(0.3f, -0.6f, 0.23f, -1.36f, -0.22f, -1.9f)
                lineToRelative(-0.11f, -0.12f)
                lineToRelative(-2.23f, -2.22f)
                arcTo(5.48f, 5.48f, 0f, false, false, 11.9f, 14f)
                close()
                moveToRelative(-5.4f, -3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.46f, 7.38f)
                lineToRelative(2.82f, 2.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 1.14f)
                lineToRelative(-0.09f, -0.08f)
                lineToRelative(-2.9f, -2.9f)
                arcTo(4.5f, 4.5f, 0f, true, true, 6.5f, 10.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(14f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _PeopleSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSearch24: ImageVector? = null
