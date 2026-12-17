package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyOff48: ImageVector
    get() {
        if (_TrophyOff48 != null) {
            return _TrophyOff48!!
        }
        _TrophyOff48 = ImageVector.Builder(
            name = "TrophyOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.93f, 8.7f)
                lineTo(4.37f, 6.12f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineToRelative(37.5f, 37.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-12.1f, -12.1f)
                arcToRelative(11.92f, 11.92f, 0f, false, true, -4.52f, 1.4f)
                verticalLineToRelative(3.57f)
                horizontalLineTo(31f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(0.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(5.75f)
                verticalLineToRelative(-3.56f)
                arcToRelative(12.01f, 12.01f, 0f, false, true, -10.38f, -8.96f)
                arcTo(6.88f, 6.88f, 0f, false, true, 6f, 17.12f)
                verticalLineToRelative(-6.37f)
                curveToRelative(0f, -0.82f, 0.36f, -1.55f, 0.93f, -2.06f)
                close()
                moveTo(12f, 13.76f)
                lineTo(8.73f, 10.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.23f, 0.25f)
                verticalLineToRelative(6.38f)
                curveTo(8.5f, 19.23f, 10f, 21f, 12f, 21.4f)
                verticalLineTo(13.77f)
                close()
                moveToRelative(23.63f, 10.21f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, -2.07f, 4.28f)
                lineTo(12.2f, 6.9f)
                arcTo(4.25f, 4.25f, 0f, false, true, 16.25f, 4f)
                horizontalLineToRelative(15.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.24f, 4f)
                horizontalLineToRelative(3.26f)
                arcTo(2.75f, 2.75f, 0f, false, true, 42f, 10.75f)
                verticalLineToRelative(6.38f)
                curveToRelative(0f, 3.62f, -2.81f, 6.6f, -6.37f, 6.85f)
                close()
                moveToRelative(0.36f, -2.57f)
                curveToRelative(2f, -0.4f, 3.51f, -2.17f, 3.51f, -4.29f)
                verticalLineToRelative(-6.37f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(36f)
                verticalLineToRelative(10.91f)
                close()
            }
        }.build()
        return _TrophyOff48!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff48: ImageVector? = null
