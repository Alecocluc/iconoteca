package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSwap24: ImageVector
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
                moveTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(8f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveTo(2f, 16.25f)
                curveTo(2f, 15.01f, 3f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.37f, 0f, 0.72f, 0.09f, 1.03f, 0.25f)
                lineTo(10.5f, 16.5f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(1.19f, 1.18f)
                curveToRelative(-0.87f, 0.5f, -2.06f, 0.83f, -3.7f, 0.83f)
                curveToRelative(-6f, 0f, -6f, -4.5f, -6f, -4.5f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(18.28f, -1.53f)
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
