package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyOff16: ImageVector
    get() {
        if (_TrophyOff16 != null) {
            return _TrophyOff16!!
        }
        _TrophyOff16 = ImageVector.Builder(
            name = "TrophyOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.84f, 10.55f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.59f, 3.3f)
                curveToRelative(-0.36f, 0.28f, -0.6f, 0.71f, -0.6f, 1.2f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.13f, 2.47f)
                arcToRelative(4f, 4f, 0f, false, false, 3.38f, 3f)
                verticalLineTo(12f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.03f)
                curveToRelative(0.48f, -0.06f, 0.93f, -0.2f, 1.34f, -0.42f)
                close()
                moveTo(3.32f, 4.03f)
                lineToRelative(0.68f, 0.68f)
                verticalLineToRelative(2.2f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.22f, 0.13f, -0.4f, 0.32f, -0.47f)
                close()
                moveToRelative(8.56f, 3.94f)
                curveToRelative(-0.11f, 0.45f, -0.3f, 0.87f, -0.55f, 1.24f)
                lineTo(4.22f, 2.1f)
                arcTo(2f, 2f, 0f, false, true, 6f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.12f, 2.47f)
                close()
                moveTo(12f, 4f)
                verticalLineToRelative(2.91f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.41f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _TrophyOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff16: ImageVector? = null
