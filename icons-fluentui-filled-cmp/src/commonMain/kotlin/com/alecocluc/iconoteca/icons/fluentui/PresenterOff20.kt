package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenterOff20: ImageVector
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
                moveTo(7.15f, 7.85f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.42f, -0.15f, 0.65f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.3f)
                lineToRelative(1f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, 0.86f)
                lineToRelative(3.7f, 3.56f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.23f, 0.16f, 0.36f)
                verticalLineToRelative(1.72f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.36f)
                lineToRelative(0.29f, -0.27f)
                lineToRelative(3.7f, 3.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-10f, -10f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(5f, 5f)
                close()
                moveToRelative(9.7f, 3.01f)
                lineToRelative(-1.97f, 1.9f)
                lineTo(12.12f, 10f)
                horizontalLineToRelative(4.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.86f)
                close()
                moveTo(13f, 9f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(2.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                close()
                moveToRelative(-3f, -3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _PresenterOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenterOff20: ImageVector? = null
