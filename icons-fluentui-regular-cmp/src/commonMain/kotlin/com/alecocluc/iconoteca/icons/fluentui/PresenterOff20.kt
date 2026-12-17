package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenterOff20: ImageVector
    get() {
        if (_PresenterOff20 != null) {
            return _PresenterOff20!!
        }
        _PresenterOff20 = ImageVector.Builder(
            name = "PresenterOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 8.5f)
                curveToRelative(0f, -0.23f, 0.05f, -0.45f, 0.15f, -0.65f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.71f, -3.7f)
                lineToRelative(-0.29f, 0.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.36f)
                verticalLineToRelative(1.72f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 16.5f)
                verticalLineToRelative(-1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.36f)
                lineToRelative(-3.7f, -3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, -0.86f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(3.3f, 2.5f)
                horizontalLineTo(4.72f)
                lineToRelative(2.81f, 2.7f)
                curveToRelative(0.3f, 0.29f, 0.46f, 0.68f, 0.46f, 1.08f)
                verticalLineToRelative(1.72f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1.72f)
                curveToRelative(0f, -0.4f, 0.17f, -0.8f, 0.46f, -1.08f)
                lineToRelative(0.27f, -0.26f)
                lineTo(10.3f, 11f)
                close()
                moveTo(12f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-0.88f, 4f)
                horizontalLineToRelative(1.38f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.12f)
                lineToRelative(1f, 1f)
                close()
                moveToRelative(4.76f, 4.76f)
                lineToRelative(-0.7f, -0.7f)
                lineTo(15.26f, 11f)
                horizontalLineToRelative(-2.15f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(4.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.86f)
                lineToRelative(-1.98f, 1.9f)
                close()
            }
        }.build()
        return _PresenterOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenterOff20: ImageVector? = null
