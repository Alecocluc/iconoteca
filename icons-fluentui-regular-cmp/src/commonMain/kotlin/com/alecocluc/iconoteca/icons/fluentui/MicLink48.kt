package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicLink48: ImageVector
    get() {
        if (_MicLink48 != null) {
            return _MicLink48!!
        }
        _MicLink48 = ImageVector.Builder(
            name = "MicLink48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(12f)
                close()
                moveToRelative(8f, -5.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.5f)
                verticalLineToRelative(12f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                verticalLineTo(12f)
                arcTo(5.5f, 5.5f, 0f, false, false, 22f, 6.5f)
                close()
                moveToRelative(0f, 32.75f)
                curveToRelative(0f, 1.4f, 0.34f, 2.73f, 0.94f, 3.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.44f, -0.38f)
                verticalLineToRelative(-5.08f)
                arcTo(14f, 14f, 0f, false, true, 8f, 23.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcTo(11.5f, 11.5f, 0f, false, false, 23.03f, 35.2f)
                arcTo(8.41f, 8.41f, 0f, false, false, 22f, 39.25f)
                close()
                moveTo(33.98f, 31f)
                arcTo(13.93f, 13.93f, 0f, false, false, 36f, 23.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                curveToRelative(0f, 2.75f, -0.96f, 5.27f, -2.57f, 7.25f)
                horizontalLineToRelative(3.05f)
                close()
                moveTo(24f, 39.25f)
                curveTo(24f, 35.8f, 26.8f, 33f, 30.25f, 33f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 24f, 39.25f)
                close()
                moveToRelative(22f, 0f)
                curveTo(46f, 35.8f, 43.2f, 33f, 39.75f, 33f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(3.45f, 0f, 6.25f, -2.8f, 6.25f, -6.25f)
                close()
                moveToRelative(-17f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _MicLink48!!
    }

@Suppress("ObjectPropertyName")
private var _MicLink48: ImageVector? = null
