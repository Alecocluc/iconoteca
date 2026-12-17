package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleChat32: ImageVector
    get() {
        if (_PeopleChat32 != null) {
            return _PeopleChat32!!
        }
        _PeopleChat32 = ImageVector.Builder(
            name = "PeopleChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 9.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(21f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-7f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 1.1f, 0.2f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -1.58f, 1.8f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(20.29f)
                lineToRelative(0.09f, 0.4f)
                curveToRelative(0.09f, 0.35f, 0.27f, 0.82f, 0.64f, 1.29f)
                curveToRelative(0.7f, 0.9f, 2.25f, 2.02f, 5.77f, 2.02f)
                curveToRelative(1.5f, 0f, 2.64f, -0.2f, 3.51f, -0.5f)
                arcToRelative(9.12f, 9.12f, 0f, false, false, 0.12f, 2.05f)
                curveToRelative(-1f, 0.28f, -2.2f, 0.45f, -3.63f, 0.45f)
                curveToRelative(-3.98f, 0f, -6.18f, -1.29f, -7.35f, -2.8f)
                arcTo(5.56f, 5.56f, 0f, false, true, 2f, 20.24f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(7f, 14.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -6.63f, -3.99f)
                lineToRelative(-0.85f, 3.37f)
                curveToRelative(-0.1f, 0.37f, 0.24f, 0.7f, 0.6f, 0.6f)
                lineToRelative(3.37f, -0.85f)
                curveToRelative(1.05f, 0.56f, 2.24f, 0.87f, 3.51f, 0.87f)
                close()
                moveToRelative(-3.5f, -8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PeopleChat32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat32: ImageVector? = null
