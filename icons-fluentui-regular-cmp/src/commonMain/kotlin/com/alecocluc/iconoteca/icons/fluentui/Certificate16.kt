package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Certificate16: ImageVector
    get() {
        if (_Certificate16 != null) {
            return _Certificate16!!
        }
        _Certificate16 = ImageVector.Builder(
            name = "Certificate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.35f)
                arcToRelative(4f, 4f, 0f, false, false, 0.46f, -0.65f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.54f)
                curveToRelative(-0.38f, 0.21f, -0.71f, 0.49f, -1f, 0.81f)
                verticalLineTo(4f)
                close()
                moveToRelative(5.65f, 2f)
                curveToRelative(-0.62f, -0.55f, -1.41f, -0.9f, -2.28f, -0.98f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4.5f, 5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.65f)
                close()
                moveTo(8.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(7f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-5f, 3.44f)
                verticalLineToRelative(2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.52f, -0.03f)
                lineTo(4f, 14.1f)
                lineToRelative(1.22f, 0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.08f, -0.26f)
                verticalLineToRelative(-2.06f)
                curveToRelative(-0.6f, 0.35f, -1.27f, 0.56f, -2f, 0.56f)
                reflectiveCurveToRelative(-1.4f, -0.21f, -2f, -0.56f)
                close()
            }
        }.build()
        return _Certificate16!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate16: ImageVector? = null
