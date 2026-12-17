package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyOff32: ImageVector
    get() {
        if (_TrophyOff32 != null) {
            return _TrophyOff32!!
        }
        _TrophyOff32 = ImageVector.Builder(
            name = "TrophyOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.54f, 5.95f)
                lineTo(2.29f, 3.71f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-8.6f, -8.6f)
                curveToRelative(-0.83f, 0.42f, -1.73f, 0.7f, -2.7f, 0.83f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.66f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-13f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 28.5f)
                verticalLineToRelative(-1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-2.06f)
                arcToRelative(8f, 8f, 0f, false, true, -6.74f, -5.95f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 11.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.59f, 0.2f, -1.12f, 0.54f, -1.55f)
                close()
                moveTo(8f, 9.41f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.09f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, 2.45f)
                verticalLineTo(9.41f)
                close()
                moveTo(23.75f, 16f)
                curveToRelative(-0.27f, 1.05f, -0.74f, 2.01f, -1.38f, 2.85f)
                lineTo(8.04f, 4.5f)
                arcTo(3f, 3f, 0f, false, true, 11f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 7.5f)
                verticalLineToRelative(4f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.25f, 4.5f)
                close()
                moveToRelative(0.25f, -2.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(6.95f)
                close()
            }
        }.build()
        return _TrophyOff32!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff32: ImageVector? = null
