package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleChat48: ImageVector
    get() {
        if (_PeopleChat48 != null) {
            return _PeopleChat48!!
        }
        _PeopleChat48 = ImageVector.Builder(
            name = "PeopleChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 22f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(18f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineTo(30f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                curveToRelative(2.15f, 0f, 3.94f, -0.25f, 5.44f, -0.66f)
                arcToRelative(13.02f, 13.02f, 0f, false, true, 4.23f, -13.32f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, -0.42f, -0.02f)
                horizontalLineTo(6.75f)
                close()
                moveTo(34f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, -5.26f, 20.66f)
                lineToRelative(-4.52f, 1.3f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.18f, -1.18f)
                lineToRelative(1.3f, -4.52f)
                arcTo(11f, 11f, 0f, false, true, 34f, 24f)
                close()
                moveToRelative(5f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(-9f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PeopleChat48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat48: ImageVector? = null
