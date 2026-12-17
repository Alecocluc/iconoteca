package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonAdd20: ImageVector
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
                moveToRelative(-6f, 2f)
                curveToRelative(0f, -1.28f, 0.44f, -2.45f, 1.17f, -3.39f)
                arcTo(6f, 6f, 0f, true, false, 14.2f, 11f)
                arcTo(5.5f, 5.5f, 0f, false, true, 9f, 5.5f)
                close()
                moveTo(9f, 15f)
                curveToRelative(1.49f, 0f, 2.87f, -0.46f, 4f, -1.25f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(9f, 16f)
                lineToRelative(-3.2f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-3.75f)
                arcTo(6.97f, 6.97f, 0f, false, false, 9f, 15f)
                close()
            }
        }.build()
        return _RibbonAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonAdd20: ImageVector? = null
