package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown24: ImageVector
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
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.97f, 10.78f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.47f, -1.05f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -15.93f, 4.4f)
                lineToRelative(0.15f, 0.28f)
                lineToRelative(-1.1f, 3.98f)
                lineToRelative(3.98f, -1.11f)
                lineToRelative(0.27f, 0.15f)
                arcToRelative(8.45f, 8.45f, 0f, false, false, 3.86f, 1.07f)
                curveToRelative(0.28f, 0.54f, 0.64f, 1.03f, 1.05f, 1.47f)
                arcToRelative(10.14f, 10.14f, 0f, false, true, -5.37f, -1.08f)
                lineTo(3.6f, 21.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.54f, -1.54f)
                lineToRelative(1.06f, -3.83f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(11f, 15.5f)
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
