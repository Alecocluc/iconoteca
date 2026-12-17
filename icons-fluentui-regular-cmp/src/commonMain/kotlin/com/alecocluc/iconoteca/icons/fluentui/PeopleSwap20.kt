package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleSwap20: ImageVector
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
                moveTo(6.75f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveTo(3.5f, 6.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveToRelative(7.85f, 4.78f)
                arcTo(2f, 2f, 0f, false, false, 10f, 11f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(13.08f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 0.01f, 0.18f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 0.67f, 1.8f)
                curveTo(2.88f, 16.09f, 4.24f, 17f, 6.75f, 17f)
                curveToRelative(1.48f, 0f, 2.56f, -0.32f, 3.34f, -0.79f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(1.53f, 1.53f, 0f, false, true, -0.08f, -0.09f)
                curveToRelative(-0.6f, 0.31f, -1.44f, 0.53f, -2.61f, 0.53f)
                curveToRelative(-2.24f, 0f, -3.26f, -0.8f, -3.74f, -1.5f)
                arcToRelative(2.95f, 2.95f, 0f, false, true, -0.5f, -1.42f)
                lineToRelative(-0.01f, -0.02f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.64f, 0.23f)
                lineToRelative(0.71f, -0.7f)
                close()
                moveTo(14.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(12f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(0.85f, 5.35f)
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
