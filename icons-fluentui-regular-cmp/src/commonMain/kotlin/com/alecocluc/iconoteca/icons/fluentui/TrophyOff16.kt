package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TrophyOff16: ImageVector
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
                moveTo(3.32f, 4.03f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 4.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineToRelative(-2.2f)
                lineToRelative(-0.68f, -0.68f)
                close()
                moveTo(2.6f, 3.3f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-4.3f, -4.3f)
                curveToRelative(-0.42f, 0.21f, -0.87f, 0.36f, -1.35f, 0.42f)
                verticalLineTo(12f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(14f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.03f)
                arcToRelative(4f, 4f, 0f, false, true, -3.38f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 5.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.49f, 0.23f, -0.92f, 0.6f, -1.2f)
                close()
                moveToRelative(6.5f, 6.5f)
                lineToRelative(-4.1f, -4.1f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, 4.1f, 2.8f)
                close()
                moveToRelative(1.9f, -2.73f)
                curveToRelative(0f, 0.51f, -0.14f, 1f, -0.38f, 1.41f)
                lineToRelative(0.72f, 0.73f)
                curveToRelative(0.25f, -0.37f, 0.44f, -0.8f, 0.55f, -1.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 5.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.78f, 1.1f)
                lineToRelative(0.79f, 0.78f)
                arcTo(1f, 1f, 0f, false, true, 6f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.07f)
                close()
                moveToRelative(1f, -0.16f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.29f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.65f, -0.4f, 1.2f, -1f, 1.41f)
                close()
                moveTo(5f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _TrophyOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff16: ImageVector? = null
