package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Share24: ImageVector
    get() {
        if (_Share24 != null) {
            return _Share24!!
        }
        _Share24 = ImageVector.Builder(
            name = "Share24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                lineToRelative(0.01f, 0.23f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.24f, 2.02f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 17.25f, 21f)
                horizontalLineTo(6.75f)
                curveToRelative(-2f, 0f, -3.64f, -1.58f, -3.75f, -3.56f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(4.69f, -0.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, 0.11f)
                lineToRelative(7f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.03f, 1.11f)
                lineToRelative(-7f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.27f, -0.54f)
                verticalLineToRelative(-2.98f)
                arcToRelative(7.24f, 7.24f, 0f, false, false, -2.94f, 0.77f)
                arcToRelative(11.43f, 11.43f, 0f, false, false, -3.69f, 3.3f)
                lineToRelative(-0.27f, 0.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, -0.45f)
                curveToRelative(0f, -2.86f, 0.69f, -5.59f, 2.17f, -7.63f)
                arcToRelative(8f, 8f, 0f, false, true, 6.08f, -3.34f)
                verticalLineTo(2.65f)
                curveToRelative(0.04f, -0.26f, 0.2f, -0.47f, 0.44f, -0.58f)
                close()
                moveTo(16f, 6.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, -5.62f, 2.75f)
                arcToRelative(10.23f, 10.23f, 0f, false, false, -1.72f, 4.5f)
                arcTo(9.23f, 9.23f, 0f, false, true, 15.24f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, 0.75f)
                verticalLineToRelative(1.98f)
                lineToRelative(5.13f, -4.95f)
                lineTo(16f, 4.38f)
                verticalLineToRelative(1.87f)
                close()
            }
        }.build()
        return _Share24!!
    }

@Suppress("ObjectPropertyName")
private var _Share24: ImageVector? = null
