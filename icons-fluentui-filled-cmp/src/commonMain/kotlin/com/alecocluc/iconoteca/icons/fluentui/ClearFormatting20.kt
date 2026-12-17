package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClearFormatting20: ImageVector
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
                moveTo(4.47f, 3f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.75f, 0.65f)
                lineToRelative(-0.13f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.49f, 0.2f)
                lineToRelative(0.04f, -0.35f)
                horizontalLineTo(7.9f)
                lineToRelative(-1.57f, 9f)
                horizontalLineToRelative(-0.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.4f)
                lineToRelative(1.57f, -9f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-0.02f, 0.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.2f)
                lineToRelative(0.14f, -1.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.85f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(2.75f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.6f)
                arcToRelative(5.46f, 5.46f, 0f, false, true, -0.5f, -1.5f)
                horizontalLineTo(2.74f)
                close()
                moveToRelative(16.25f, -1f)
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
