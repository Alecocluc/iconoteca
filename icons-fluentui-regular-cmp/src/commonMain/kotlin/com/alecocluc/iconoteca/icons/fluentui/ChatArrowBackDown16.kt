package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown16: ImageVector
    get() {
        if (_ChatArrowBackDown16 != null) {
            return _ChatArrowBackDown16!!
        }
        _ChatArrowBackDown16 = ImageVector.Builder(
            name = "ChatArrowBackDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 6.96f, 6.29f)
                curveToRelative(-0.36f, -0.5f, -0.8f, -0.94f, -1.3f, -1.3f)
                arcToRelative(6f, 6f, 0f, true, false, -10.73f, 5.22f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.28f, 0.05f, 0.42f)
                lineToRelative(-0.69f, 2.08f)
                lineToRelative(2.08f, -0.7f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.42f, 0.06f)
                arcToRelative(6f, 6f, 0f, false, false, 1.2f, 0.58f)
                curveToRelative(0.36f, 0.5f, 0.8f, 0.95f, 1.3f, 1.31f)
                arcToRelative(6.96f, 6.96f, 0f, false, true, -2.83f, -0.92f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(2.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                lineToRelative(-1.76f, 1.75f)
                curveToRelative(-0.09f, 0.1f, -0.14f, 0.22f, -0.14f, 0.35f)
                curveToRelative(0f, 0.14f, 0.05f, 0.26f, 0.15f, 0.35f)
                lineTo(8.9f, 13.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13f, 8.75f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ChatArrowBackDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown16: ImageVector? = null
