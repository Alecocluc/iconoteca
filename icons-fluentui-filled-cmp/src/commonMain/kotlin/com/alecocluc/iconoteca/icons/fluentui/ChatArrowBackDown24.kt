package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatArrowBackDown24: ImageVector
    get() {
        if (_ChatArrowBackDown24 != null) {
            return _ChatArrowBackDown24!!
        }
        _ChatArrowBackDown24 = ImageVector.Builder(
            name = "ChatArrowBackDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -18.86f, 4.65f)
                lineToRelative(-1.11f, 4.29f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 1.04f, 1.04f)
                lineToRelative(4.29f, -1.12f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 5.42f, 1.11f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 9.19f, -9.19f)
                lineTo(22f, 12f)
                close()
                moveToRelative(1f, 5.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-6.65f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(2.04f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-2.04f)
                lineToRelative(0.64f, 0.65f)
                close()
            }
        }.build()
        return _ChatArrowBackDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown24: ImageVector? = null
