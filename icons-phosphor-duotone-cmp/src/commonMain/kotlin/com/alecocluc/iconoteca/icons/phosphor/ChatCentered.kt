package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatCentered: ImageVector
    get() {
        if (_ChatCentered != null) {
            return _ChatCentered!!
        }
        _ChatCentered = ImageVector.Builder(
            name = "ChatCentered",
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(99.47f)
                lineToRelative(14.81f, 24.23f)
                arcToRelative(16f, 16f, 0f, false, false, 27.41f, 0.06f)
                lineTo(156.53f, 200f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(156.53f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, -13.69f, 7.71f)
                lineTo(128f, 216f)
                lineToRelative(-14.85f, -24.3f)
                arcTo(16.08f, 16.08f, 0f, false, false, 99.47f, 184f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _ChatCentered!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCentered: ImageVector? = null
