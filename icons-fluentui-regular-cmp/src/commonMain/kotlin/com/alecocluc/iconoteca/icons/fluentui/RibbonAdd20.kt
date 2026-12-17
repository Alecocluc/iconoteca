package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonAdd20: ImageVector
    get() {
        if (_RibbonAdd20 != null) {
            return _RibbonAdd20!!
        }
        _RibbonAdd20 = ImageVector.Builder(
            name = "RibbonAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineTo(3.5f)
                close()
                moveTo(9f, 2f)
                curveToRelative(0.4f, 0f, 0.79f, 0.04f, 1.17f, 0.11f)
                curveToRelative(-0.23f, 0.29f, -0.42f, 0.6f, -0.59f, 0.92f)
                arcToRelative(5f, 5f, 0f, true, false, 3.54f, 7.8f)
                curveToRelative(0.35f, 0.09f, 0.71f, 0.14f, 1.08f, 0.16f)
                arcToRelative(6.03f, 6.03f, 0f, false, true, -1.2f, 1.48f)
                verticalLineToRelative(5.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.43f)
                lineTo(9f, 16.08f)
                lineToRelative(-3.25f, 1.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 17.5f)
                verticalLineToRelative(-5.03f)
                arcTo(5.98f, 5.98f, 0f, false, true, 9f, 2f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(-1.1f, 0f, -2.12f, -0.3f, -3f, -0.8f)
                verticalLineToRelative(3.44f)
                lineToRelative(2.75f, -1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0f)
                lineTo(12f, 16.64f)
                verticalLineTo(13.2f)
                curveToRelative(-0.88f, 0.5f, -1.9f, 0.8f, -3f, 0.8f)
                close()
            }
        }.build()
        return _RibbonAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonAdd20: ImageVector? = null
