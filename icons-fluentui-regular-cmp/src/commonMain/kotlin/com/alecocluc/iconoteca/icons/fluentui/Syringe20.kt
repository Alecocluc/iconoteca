package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Syringe20: ImageVector
    get() {
        if (_Syringe20 != null) {
            return _Syringe20!!
        }
        _Syringe20 = ImageVector.Builder(
            name = "Syringe20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.4f, -0.4f)
                lineToRelative(-1.8f, 1.8f)
                lineToRelative(1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15f, 8.71f)
                lineToRelative(-5.56f, 5.56f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.77f, 0.73f)
                horizontalLineTo(5.71f)
                lineToRelative(-2.86f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(5f, 14.29f)
                verticalLineToRelative(-1.96f)
                curveToRelative(0f, -0.66f, 0.26f, -1.3f, 0.73f, -1.77f)
                lineTo(11.3f, 5f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.9f, 1.9f)
                lineToRelative(1.8f, -1.8f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(10f, 7.7f)
                lineToRelative(-0.8f, 0.79f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.65f, -0.64f)
                lineToRelative(-0.8f, 0.79f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(7f, 10.71f)
                lineToRelative(-0.56f, 0.56f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6f, 12.33f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(14.3f, 8f)
                lineTo(12f, 5.7f)
                lineTo(10.7f, 7f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 7.71f)
                close()
                moveToRelative(6.04f, -2.96f)
                lineToRelative(-0.79f, -0.8f)
                lineToRelative(-1.8f, 1.8f)
                lineToRelative(0.8f, 0.8f)
                lineToRelative(1.8f, -1.8f)
                close()
            }
        }.build()
        return _Syringe20!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe20: ImageVector? = null
