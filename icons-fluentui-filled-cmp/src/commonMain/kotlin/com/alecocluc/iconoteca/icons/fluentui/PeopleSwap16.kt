package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSwap16: ImageVector
    get() {
        if (_PeopleSwap16 != null) {
            return _PeopleSwap16!!
        }
        _PeopleSwap16 = ImageVector.Builder(
            name = "PeopleSwap16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 0.35f, 0.03f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1f, 1f)
                curveToRelative(-0.72f, 0.28f, -1.56f, 0.44f, -2.44f, 0.44f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 12.73f, 0.5f, 11.97f, 0.5f, 11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(5.65f, 0.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(14.29f, 12f)
                horizontalLineTo(8.71f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(8.71f, 11f)
                horizontalLineToRelative(5.58f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(5f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.5f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
            }
        }.build()
        return _PeopleSwap16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSwap16: ImageVector? = null
