package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatCenteredText: ImageVector
    get() {
        if (_ChatCenteredText != null) {
            return _ChatCenteredText!!
        }
        _ChatCenteredText = ImageVector.Builder(
            name = "ChatCenteredText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(97.23f)
                lineToRelative(13.62f, 22.29f)
                arcToRelative(20f, 20f, 0f, false, false, 34.25f, 0.08f)
                lineTo(158.77f, 204f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(156.53f)
                arcToRelative(20f, 20f, 0f, false, false, -17.1f, 9.63f)
                lineTo(128f, 208.33f)
                lineToRelative(-11.41f, -18.67f)
                arcTo(20.1f, 20.1f, 0f, false, false, 99.47f, 180f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(84f, 100f)
                arcTo(12f, 12f, 0f, false, true, 96f, 88f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 100f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 140f)
                close()
            }
        }.build()
        return _ChatCenteredText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCenteredText: ImageVector? = null
