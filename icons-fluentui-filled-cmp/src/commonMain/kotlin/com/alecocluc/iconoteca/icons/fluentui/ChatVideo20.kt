package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatVideo20: ImageVector
    get() {
        if (_ChatVideo20 != null) {
            return _ChatVideo20!!
        }
        _ChatVideo20 = ImageVector.Builder(
            name = "ChatVideo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(0.35f)
                lineToRelative(0.03f, 0.38f)
                curveToRelative(0.1f, 1.01f, 0.38f, 1.99f, 0.83f, 2.89f)
                lineToRelative(0.06f, 0.12f)
                lineToRelative(-0.9f, 3.64f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.08f)
                curveToRelative(0.03f, 0.3f, 0.31f, 0.52f, 0.62f, 0.45f)
                lineToRelative(3.65f, -0.91f)
                lineToRelative(0.12f, 0.06f)
                arcTo(8f, 8f, 0f, false, false, 18f, 10f)
                close()
                moveTo(6f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                close()
                moveToRelative(7.15f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.36f)
                verticalLineToRelative(3.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, 0.36f)
                lineTo(12f, 11f)
                verticalLineTo(9f)
                lineToRelative(1.15f, -1.15f)
                close()
            }
        }.build()
        return _ChatVideo20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatVideo20: ImageVector? = null
