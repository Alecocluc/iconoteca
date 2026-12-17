package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatCenteredText: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(156.53f)
                arcToRelative(8f, 8f, 0f, false, false, -6.86f, 3.88f)
                lineToRelative(-14.81f, 24.24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.72f, 0f)
                lineToRelative(-14.81f, -24.24f)
                arcTo(8f, 8f, 0f, false, false, 99.47f, 192f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 104f)
                close()
                moveToRelative(8f, 40f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(156.53f)
                lineToRelative(-14.84f, 24.29f)
                arcToRelative(16f, 16f, 0f, false, true, -27.41f, -0.06f)
                lineTo(99.47f, 200f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(40f)
                verticalLineTo(184f)
                horizontalLineTo(99.47f)
                arcToRelative(16.08f, 16.08f, 0f, false, true, 13.7f, 7.73f)
                lineTo(128f, 216f)
                lineToRelative(14.82f, -24.32f)
                arcTo(16.07f, 16.07f, 0f, false, true, 156.53f, 184f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _ChatCenteredText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCenteredText: ImageVector? = null
