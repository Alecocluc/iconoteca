package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSwap28: ImageVector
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
                moveTo(14f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(1.01f, 6.51f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(1.9f, 1.89f)
                arcTo(9.46f, 9.46f, 0f, false, true, 9.5f, 24f)
                curveTo(2f, 24f, 2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                lineToRelative(0.26f, 0.01f)
                close()
                moveTo(20f, 14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveToRelative(-2.22f, 2.78f)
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
