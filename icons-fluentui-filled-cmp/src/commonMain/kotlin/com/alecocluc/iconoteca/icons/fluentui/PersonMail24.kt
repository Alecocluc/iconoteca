package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonMail24: ImageVector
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
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(5.06f, 20.92f, 7.58f, 22f, 11f, 22f)
                horizontalLineToRelative(0.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.05f, -0.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(11f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(6.51f, 16.93f)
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
