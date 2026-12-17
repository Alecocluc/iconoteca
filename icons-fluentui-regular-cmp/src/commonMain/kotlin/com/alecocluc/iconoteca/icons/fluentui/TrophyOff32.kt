package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TrophyOff32: ImageVector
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
                moveTo(18.18f, 19.6f)
                lineTo(10f, 11.41f)
                verticalLineTo(14f)
                arcToRelative(6f, 6f, 0f, false, false, 8.18f, 5.6f)
                close()
                moveTo(8f, 9.41f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.09f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, 2.45f)
                verticalLineTo(9.41f)
                close()
                moveTo(22f, 14f)
                curveToRelative(0f, 1.26f, -0.4f, 2.44f, -1.06f, 3.4f)
                lineToRelative(1.43f, 1.44f)
                curveToRelative(0.64f, -0.84f, 1.11f, -1.8f, 1.38f, -2.85f)
                arcTo(4.5f, 4.5f, 0f, false, false, 28f, 11.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, -2.96f, 2.5f)
                lineTo(10f, 6.46f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(2f, -7f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(7f)
                close()
                moveTo(10f, 27.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _TrophyOff32!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff32: ImageVector? = null
