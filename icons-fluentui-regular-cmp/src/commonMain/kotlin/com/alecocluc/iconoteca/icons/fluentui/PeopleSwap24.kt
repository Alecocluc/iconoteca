package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleSwap24: ImageVector
    get() {
        if (_PeopleSwap24 != null) {
            return _PeopleSwap24!!
        }
        _PeopleSwap24 = ImageVector.Builder(
            name = "PeopleSwap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(14f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-1.22f, 5.25f)
                curveToRelative(-0.31f, -0.16f, -0.66f, -0.25f, -1.03f, -0.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.28f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 0.01f, 0.2f)
                curveToRelative(0.02f, 0.14f, 0.04f, 0.32f, 0.1f, 0.53f)
                curveToRelative(0.09f, 0.42f, 0.29f, 0.98f, 0.68f, 1.55f)
                curveTo(3.61f, 19.97f, 5.17f, 21f, 8f, 21f)
                curveToRelative(1.6f, 0f, 2.8f, -0.33f, 3.7f, -0.83f)
                lineToRelative(-1.13f, -1.12f)
                curveToRelative(-0.61f, 0.27f, -1.45f, 0.45f, -2.57f, 0.45f)
                curveToRelative(-2.42f, 0f, -3.49f, -0.85f, -3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.52f, -1.43f)
                verticalLineToRelative(-0.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.28f)
                lineToRelative(1.25f, -1.25f)
                close()
                moveToRelative(7.5f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(20.44f, 17f)
                horizontalLineToRelative(-6.88f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                horizontalLineToRelative(6.88f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
            }
        }.build()
        return _PeopleSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSwap24: ImageVector? = null
