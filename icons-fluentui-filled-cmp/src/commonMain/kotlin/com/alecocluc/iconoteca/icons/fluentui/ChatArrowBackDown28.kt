package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatArrowBackDown28: ImageVector
    get() {
        if (_ChatArrowBackDown28 != null) {
            return _ChatArrowBackDown28!!
        }
        _ChatArrowBackDown28 = ImageVector.Builder(
            name = "ChatArrowBackDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 23.93f, 1.32f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -10.6f, 10.6f)
                arcToRelative(12.14f, 12.14f, 0f, false, true, -6.97f, -1.32f)
                lineTo(3.6f, 25.95f)
                curveToRelative(-0.94f, 0.27f, -1.8f, -0.6f, -1.54f, -1.54f)
                lineToRelative(1.36f, -4.77f)
                curveTo(2.5f, 17.96f, 2f, 16.04f, 2f, 14f)
                close()
                moveToRelative(25f, 6.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 13f, 0f)
                close()
                moveToRelative(-8.15f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(17.71f, 21f)
                horizontalLineToRelative(2.54f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23f, 18.25f)
                verticalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 22f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(1.14f, 1.15f)
                close()
            }
        }.build()
        return _ChatArrowBackDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown28: ImageVector? = null
