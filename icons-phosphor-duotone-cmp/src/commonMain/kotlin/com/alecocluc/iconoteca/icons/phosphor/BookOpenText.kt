package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BookOpenText: ImageVector
    get() {
        if (_BookOpenText != null) {
            return _BookOpenText!!
        }
        _BookOpenText = ImageVector.Builder(
            name = "BookOpenText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 232f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(160f)
                arcToRelative(40f, 40f, 0f, false, false, -32f, 16f)
                arcTo(40f, 40f, 0f, false, false, 96f, 48f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(96f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveTo(96f, 192f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                horizontalLineTo(96f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineTo(200f)
                arcTo(39.81f, 39.81f, 0f, false, false, 96f, 192f)
                close()
                moveToRelative(128f, 0f)
                horizontalLineTo(160f)
                arcToRelative(39.81f, 39.81f, 0f, false, false, -24f, 8f)
                verticalLineTo(88f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(64f)
                close()
                moveTo(160f, 88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(48f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 208f, 128f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 208f, 160f)
                close()
            }
        }.build()
        return _BookOpenText!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenText: ImageVector? = null
