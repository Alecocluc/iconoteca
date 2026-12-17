package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonMail24: ImageVector
    get() {
        if (_PersonMail24 != null) {
            return _PersonMail24!!
        }
        _PersonMail24 = ImageVector.Builder(
            name = "PersonMail24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 15.5f)
                curveToRelative(0f, -0.56f, 0.19f, -1.08f, 0.5f, -1.5f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 14f, 3f, 15f, 3f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(5.47f, 21.1f, 7.85f, 22f, 11f, 22f)
                horizontalLineToRelative(0.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.05f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.4f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(11f)
                close()
                moveTo(11f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(6.51f, 15.43f)
                lineToRelative(-5.5f, -3.2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -1.73f)
                horizontalLineTo(21f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.97f)
                lineToRelative(-5.49f, 2.96f)
                close()
                moveToRelative(0.23f, 1.01f)
                lineTo(23f, 17.11f)
                verticalLineTo(21f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4.13f)
                lineToRelative(5.25f, 3.06f)
                curveToRelative(0.15f, 0.09f, 0.33f, 0.1f, 0.49f, 0.01f)
                close()
            }
        }.build()
        return _PersonMail24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail24: ImageVector? = null
