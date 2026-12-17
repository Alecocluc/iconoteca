package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Globe48: ImageVector
    get() {
        if (_Globe48 != null) {
            return _Globe48!!
        }
        _Globe48 = ImageVector.Builder(
            name = "Globe48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.72f, 32.5f)
                arcToRelative(29.9f, 29.9f, 0f, false, true, -1.93f, 6.4f)
                arcToRelative(12.7f, 12.7f, 0f, false, true, -2.62f, 4.02f)
                curveTo(25.3f, 43.75f, 24.57f, 44f, 24f, 44f)
                curveToRelative(-0.57f, 0f, -1.3f, -0.25f, -2.17f, -1.08f)
                arcToRelative(12.7f, 12.7f, 0f, false, true, -2.62f, -4.03f)
                arcToRelative(29.9f, 29.9f, 0f, false, true, -1.93f, -6.39f)
                horizontalLineToRelative(13.44f)
                close()
                moveToRelative(2.54f, 0f)
                curveToRelative(-0.82f, 4.55f, -2.3f, 8.35f, -4.15f, 10.84f)
                arcToRelative(20.05f, 20.05f, 0f, false, false, 13f, -10.84f)
                horizontalLineToRelative(-8.85f)
                close()
                moveToRelative(9.82f, -2.5f)
                horizontalLineToRelative(-9.44f)
                arcToRelative(49.4f, 49.4f, 0f, false, false, 0.06f, -11.5f)
                horizontalLineToRelative(9.53f)
                arcToRelative(20.01f, 20.01f, 0f, false, true, -0.15f, 11.5f)
                close()
                moveToRelative(-11.96f, 0f)
                horizontalLineTo(16.88f)
                arcToRelative(46.71f, 46.71f, 0f, false, true, -0.06f, -11.5f)
                horizontalLineToRelative(14.36f)
                arcToRelative(47f, 47f, 0f, false, true, -0.06f, 11.5f)
                close()
                moveToRelative(-16.76f, 0f)
                arcToRelative(49.4f, 49.4f, 0f, false, true, -0.06f, -11.5f)
                horizontalLineTo(4.77f)
                arcTo(20.01f, 20.01f, 0f, false, false, 4.92f, 30f)
                horizontalLineToRelative(9.44f)
                close()
                moveToRelative(-8.47f, 2.5f)
                arcToRelative(20.05f, 20.05f, 0f, false, false, 13f, 10.84f)
                curveToRelative(-1.86f, -2.49f, -3.33f, -6.3f, -4.15f, -10.84f)
                horizontalLineTo(5.89f)
                close()
                moveTo(28.8f, 9.1f)
                arcTo(30.47f, 30.47f, 0f, false, true, 30.8f, 16f)
                horizontalLineTo(17.2f)
                arcToRelative(30.47f, 30.47f, 0f, false, true, 2.02f, -6.9f)
                arcToRelative(12.7f, 12.7f, 0f, false, true, 2.62f, -4.02f)
                curveTo(22.7f, 4.25f, 23.43f, 4f, 24f, 4f)
                curveToRelative(0.57f, 0f, 1.3f, 0.25f, 2.17f, 1.08f)
                curveToRelative(0.88f, 0.84f, 1.8f, 2.18f, 2.62f, 4.03f)
                close()
                moveToRelative(4.56f, 6.9f)
                horizontalLineToRelative(8.99f)
                arcTo(20.05f, 20.05f, 0f, false, false, 29.1f, 4.66f)
                curveToRelative(1.93f, 2.58f, 3.43f, 6.57f, 4.24f, 11.34f)
                close()
                moveTo(5.66f, 16f)
                horizontalLineToRelative(9f)
                curveToRelative(0.8f, -4.77f, 2.3f, -8.76f, 4.23f, -11.34f)
                arcTo(20.05f, 20.05f, 0f, false, false, 5.66f, 16f)
                close()
            }
        }.build()
        return _Globe48!!
    }

@Suppress("ObjectPropertyName")
private var _Globe48: ImageVector? = null
