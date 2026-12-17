package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClearFormatting20: ImageVector
    get() {
        if (_ClearFormatting20 != null) {
            return _ClearFormatting20!!
        }
        _ClearFormatting20 = ImageVector.Builder(
            name = "ClearFormatting20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.42f)
                lineToRelative(-0.24f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.16f)
                lineTo(4.67f, 4f)
                horizontalLineToRelative(3.57f)
                lineToRelative(-1.73f, 9.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, 0.09f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                lineToRelative(1.74f, -9.91f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.25f, 4f)
                horizontalLineToRelative(3.41f)
                lineToRelative(-0.15f, 0.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.16f)
                lineToRelative(0.25f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, -0.58f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(9.6f, 17f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.1f)
                close()
                moveToRelative(9.4f, -2.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _ClearFormatting20!!
    }

@Suppress("ObjectPropertyName")
private var _ClearFormatting20: ImageVector? = null
