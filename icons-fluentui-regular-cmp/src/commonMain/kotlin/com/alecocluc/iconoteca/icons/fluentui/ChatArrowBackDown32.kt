package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown32: ImageVector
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
                moveTo(16f, 4f)
                arcTo(12f, 12f, 0f, false, false, 5.57f, 21.94f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 0.77f)
                lineToRelative(-1.44f, 5.06f)
                lineToRelative(5.06f, -1.44f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, 0.1f)
                curveToRelative(1.67f, 0.95f, 3.59f, 1.52f, 5.64f, 1.57f)
                curveToRelative(0.42f, 0.72f, 0.93f, 1.37f, 1.52f, 1.95f)
                arcToRelative(14.16f, 14.16f, 0f, false, true, -7.78f, -1.58f)
                lineToRelative(-5.53f, 1.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.85f, -1.85f)
                lineToRelative(1.57f, -5.53f)
                arcToRelative(14f, 14f, 0f, true, true, 26.32f, -5.34f)
                arcTo(9.04f, 9.04f, 0f, false, false, 28f, 15.7f)
                arcTo(12f, 12f, 0f, false, false, 16f, 4f)
                close()
                moveToRelative(7.5f, 12f)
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
