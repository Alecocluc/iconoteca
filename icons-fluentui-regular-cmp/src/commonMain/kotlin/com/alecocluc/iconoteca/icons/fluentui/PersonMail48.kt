package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonMail48: ImageVector
    get() {
        if (_PersonMail48 != null) {
            return _PersonMail48!!
        }
        _PersonMail48 = ImageVector.Builder(
            name = "PersonMail48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(46f, 42f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-8.14f)
                lineToRelative(10.25f, 5.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, 0f)
                lineTo(46f, 33.86f)
                verticalLineTo(42f)
                close()
                moveTo(23.53f, 28f)
                curveToRelative(-0.63f, 0.7f, -1.1f, 1.56f, -1.34f, 2.5f)
                horizontalLineTo(10.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(33f)
                curveToRelative(0f, 2.74f, 1.36f, 4.8f, 3.72f, 6.25f)
                curveToRelative(2.26f, 1.37f, 5.42f, 2.15f, 9.05f, 2.24f)
                lineToRelative(0.73f, 0.01f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.7f, 0.12f, 1.37f, 0.34f, 2f)
                horizontalLineTo(22f)
                curveToRelative(-4.21f, 0f, -8.15f, -0.84f, -11.08f, -2.62f)
                curveTo(7.94f, 39.57f, 6f, 36.76f, 6f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 29.9f, 7.9f, 28f, 10.25f, 28f)
                horizontalLineToRelative(13.28f)
                close()
                moveTo(42f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, 3.98f, 3.57f)
                lineTo(35f, 37.9f)
                lineToRelative(-10.98f, -6.33f)
                arcTo(4f, 4f, 0f, false, true, 28f, 28f)
                horizontalLineToRelative(14f)
                close()
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
            }
        }.build()
        return _PersonMail48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail48: ImageVector? = null
