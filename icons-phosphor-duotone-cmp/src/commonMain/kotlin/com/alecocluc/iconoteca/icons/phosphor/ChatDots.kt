package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatDots: ImageVector
    get() {
        if (_ChatDots != null) {
            return _ChatDots!!
        }
        _ChatDots = ImageVector.Builder(
            name = "ChatDots",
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
                moveTo(116f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 72f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 160f, 128f)
                close()
            }
        }.build()
        return _ChatDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDots: ImageVector? = null
