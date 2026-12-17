package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleChat48: ImageVector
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
                moveTo(10.5f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(16f, 6f)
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
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineToRelative(1.3f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 0.03f, 0.42f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.7f, 4.16f)
                curveTo(6.47f, 36.95f, 9.82f, 39f, 16f, 39f)
                curveToRelative(2.13f, 0f, 3.93f, -0.24f, 5.44f, -0.66f)
                curveToRelative(-0.22f, -0.8f, -0.36f, -1.64f, -0.41f, -2.48f)
                curveToRelative(-1.32f, 0.39f, -2.96f, 0.64f, -5.03f, 0.64f)
                curveToRelative(-5.57f, 0f, -8.1f, -1.82f, -9.29f, -3.38f)
                arcToRelative(6.19f, 6.19f, 0f, false, true, -1.21f, -3.13f)
                verticalLineToRelative(-1.24f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(16.63f)
                curveToRelative(0.65f, -0.92f, 1.42f, -1.75f, 2.29f, -2.48f)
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
