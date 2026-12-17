package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyOff24: ImageVector
    get() {
        if (_TrophyOff24 != null) {
            return _TrophyOff24!!
        }
        _TrophyOff24 = ImageVector.Builder(
            name = "TrophyOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.48f, 4.54f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-6.39f, -6.39f)
                curveToRelative(-0.56f, 0.28f, -1.18f, 0.48f, -1.83f, 0.56f)
                verticalLineToRelative(1.55f)
                horizontalLineToRelative(1.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.25f, 3.07f)
                verticalLineTo(21.25f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.65f)
                verticalLineToRelative(-0.6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.06f, -3.24f)
                lineToRelative(0.18f, -0.01f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.55f)
                arcTo(5.76f, 5.76f, 0f, false, true, 6.27f, 12f)
                horizontalLineToRelative(-0.02f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 8.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.47f, 0.18f, -0.9f, 0.48f, -1.2f)
                close()
                moveTo(6f, 7.06f)
                lineTo(4.54f, 5.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.04f, 0.15f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.88f, 0.65f, 1.61f, 1.5f, 1.73f)
                verticalLineTo(7.06f)
                close()
                moveTo(17.23f, 12f)
                curveToRelative(-0.16f, 0.5f, -0.38f, 0.96f, -0.66f, 1.39f)
                lineTo(6.3f, 3.12f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8.25f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.16f, 0f, 2.12f, 0.88f, 2.24f, 2f)
                horizontalLineToRelative(1.27f)
                curveToRelative(0.92f, 0f, 1.67f, 0.7f, 1.74f, 1.6f)
                verticalLineToRelative(3.15f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.06f, 3.24f)
                lineToRelative(-0.2f, 0.01f)
                close()
                moveToRelative(1.53f, -6.5f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(4.98f)
                curveToRelative(0.8f, -0.11f, 1.43f, -0.76f, 1.5f, -1.58f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.18f, -0.24f)
                lineToRelative(-0.06f, -0.01f)
                close()
            }
        }.build()
        return _TrophyOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff24: ImageVector? = null
