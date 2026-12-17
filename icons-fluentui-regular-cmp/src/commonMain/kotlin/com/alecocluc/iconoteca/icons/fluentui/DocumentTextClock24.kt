package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentTextClock24: ImageVector
    get() {
        if (_DocumentTextClock24 != null) {
            return _DocumentTextClock24!!
        }
        _DocumentTextClock24 = ImageVector.Builder(
            name = "DocumentTextClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.5f)
                curveToRelative(0.47f, -0.2f, 0.98f, -0.34f, 1.5f, -0.42f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -1.08f, 1.5f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.83f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(13.6f, 2.6f)
                arcTo(2f, 2f, 0f, false, false, 12.17f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11.38f, 6.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.62f)
                lineToRelative(3.88f, 3.88f)
                close()
                moveTo(11.19f, 13f)
                arcTo(6.51f, 6.51f, 0f, false, false, 9f, 11.5f)
                horizontalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.06f)
                close()
                moveToRelative(0.94f, 1.25f)
                curveToRelative(0.27f, 0.47f, 0.48f, 0.97f, 0.63f, 1.5f)
                horizontalLineToRelative(2.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.12f)
                close()
                moveTo(13f, 17.5f)
                curveToRelative(0f, 0.34f, -0.03f, 0.67f, -0.08f, 1f)
                horizontalLineToRelative(2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.27f)
                lineToRelative(0.02f, 0.5f)
                close()
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _DocumentTextClock24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTextClock24: ImageVector? = null
