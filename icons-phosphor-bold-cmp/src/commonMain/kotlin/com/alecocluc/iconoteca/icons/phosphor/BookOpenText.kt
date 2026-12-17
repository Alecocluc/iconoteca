package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BookOpenText: ImageVector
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
            ) {
                moveTo(224f, 44f)
                horizontalLineTo(160f)
                arcToRelative(43.86f, 43.86f, 0f, false, false, -32f, 13.85f)
                arcTo(43.86f, 43.86f, 0f, false, false, 96f, 44f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 224f, 44f)
                close()
                moveTo(96f, 188f)
                horizontalLineTo(36f)
                verticalLineTo(68f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(192.81f)
                arcTo(43.79f, 43.79f, 0f, false, false, 96f, 188f)
                close()
                moveToRelative(124f, 0f)
                horizontalLineTo(160f)
                arcToRelative(43.71f, 43.71f, 0f, false, false, -20f, 4.83f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(60f)
                close()
                moveTo(164f, 96f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(44f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 208f, 148f)
                close()
            }
        }.build()
        return _BookOpenText!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenText: ImageVector? = null
