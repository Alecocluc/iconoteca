package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatArrowBackDown32: ImageVector
    get() {
        if (_ChatArrowBackDown32 != null) {
            return _ChatArrowBackDown32!!
        }
        _ChatArrowBackDown32 = ImageVector.Builder(
            name = "ChatArrowBackDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 27.95f, 1.22f)
                arcToRelative(9f, 9f, 0f, true, false, -12.73f, 12.73f)
                arcToRelative(14.16f, 14.16f, 0f, false, true, -7.78f, -1.58f)
                lineToRelative(-5.53f, 1.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.85f, -1.85f)
                lineToRelative(1.57f, -5.53f)
                arcTo(13.94f, 13.94f, 0f, false, true, 2f, 16f)
                close()
                moveToRelative(21.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-1.22f, 10.22f)
                lineTo(21.06f, 25f)
                horizontalLineToRelative(2.69f)
                curveTo(26.1f, 25f, 28f, 23.1f, 28f, 20.75f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                close()
            }
        }.build()
        return _ChatArrowBackDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown32: ImageVector? = null
