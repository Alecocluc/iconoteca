package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSwap20: ImageVector
    get() {
        if (_PeopleSwap20 != null) {
            return _PeopleSwap20!!
        }
        _PeopleSwap20 = ImageVector.Builder(
            name = "PeopleSwap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.5f, 0f)
                close()
                moveToRelative(1.35f, 4.78f)
                lineToRelative(-1.91f, 1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, -3.34f, 0.79f)
                curveTo(1.5f, 17f, 1.5f, 13f, 1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.35f, 0.53f)
                close()
                moveTo(14.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-1.65f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(11.71f, 15f)
                horizontalLineToRelative(5.58f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(17.29f, 14f)
                horizontalLineToRelative(-5.58f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _PeopleSwap20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSwap20: ImageVector? = null
