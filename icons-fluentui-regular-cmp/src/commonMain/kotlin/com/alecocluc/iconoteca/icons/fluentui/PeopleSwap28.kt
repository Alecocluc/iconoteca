package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleSwap28: ImageVector
    get() {
        if (_PeopleSwap28 != null) {
            return _PeopleSwap28!!
        }
        _PeopleSwap28 = ImageVector.Builder(
            name = "PeopleSwap28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(7f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                lineToRelative(0.26f, 0.01f)
                lineToRelative(-1.48f, 1.49f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.61f)
                lineToRelative(0.08f, 0.41f)
                curveToRelative(0.09f, 0.35f, 0.26f, 0.81f, 0.61f, 1.28f)
                curveToRelative(0.68f, 0.9f, 2.12f, 1.95f, 5.31f, 1.95f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 3.8f, -0.73f)
                lineToRelative(1.1f, 1.1f)
                arcTo(9.46f, 9.46f, 0f, false, true, 9.5f, 24f)
                curveTo(5.94f, 24f, 4f, 22.8f, 3f, 21.45f)
                arcToRelative(5.09f, 5.09f, 0f, false, true, -1f, -2.67f)
                verticalLineToRelative(-0.53f)
                close()
                moveToRelative(15.78f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-3.5f, 3.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-2.22f, -2.22f)
                horizontalLineToRelative(8.88f)
                lineToRelative(-2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(24.44f, 19f)
                horizontalLineToRelative(-8.88f)
                lineToRelative(2.22f, -2.22f)
                close()
            }
        }.build()
        return _PeopleSwap28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSwap28: ImageVector? = null
