package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatText: ImageVector
    get() {
        if (_ChatText != null) {
            return _ChatText!!
        }
        _ChatText = ImageVector.Builder(
            name = "ChatText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(82.5f)
                arcToRelative(8f, 8f, 0f, false, false, -5.15f, 1.88f)
                lineToRelative(-32.2f, 28.23f)
                arcTo(8f, 8f, 0f, false, true, 32f, 224f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(224f)
                arcToRelative(15.85f, 15.85f, 0f, false, false, 9.24f, 14.5f)
                arcTo(16.13f, 16.13f, 0f, false, false, 40f, 240f)
                arcToRelative(15.89f, 15.89f, 0f, false, false, 10.25f, -3.78f)
                arcToRelative(0.69f, 0.69f, 0f, false, false, 0.13f, -0.11f)
                lineTo(82.5f, 208f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 216f, 48f)
                close()
                moveTo(40f, 224f)
                horizontalLineToRelative(0f)
                close()
                moveTo(216f, 192f)
                horizontalLineTo(82.5f)
                arcToRelative(16f, 16f, 0f, false, false, -10.3f, 3.75f)
                lineToRelative(-0.12f, 0.11f)
                lineTo(40f, 224f)
                verticalLineTo(64f)
                horizontalLineTo(216f)
                close()
                moveTo(88f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 144f)
                close()
            }
        }.build()
        return _ChatText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatText: ImageVector? = null
