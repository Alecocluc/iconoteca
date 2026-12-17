package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneSpanIn20: ImageVector
    get() {
        if (_PhoneSpanIn20 != null) {
            return _PhoneSpanIn20!!
        }
        _PhoneSpanIn20 = ImageVector.Builder(
            name = "PhoneSpanIn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.56f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.56f, 0.35f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.56f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(2f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15f, 7.09f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7.85f, 6.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(13.71f, 10f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(-9.7f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 11f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineTo(5.14f, 8.85f)
                close()
            }
        }.build()
        return _PhoneSpanIn20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanIn20: ImageVector? = null
