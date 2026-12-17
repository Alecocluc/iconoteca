package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Calendar: ImageVector
    get() {
        if (_Calendar != null) {
            return _Calendar!!
        }
        _Calendar = ImageVector.Builder(
            name = "Calendar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(180f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(84f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(48f, 44f)
                horizontalLineTo(76f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(84f)
                horizontalLineTo(44f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 48f, 44f)
                close()
                moveTo(208f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
                moveTo(108f, 120f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(126.47f)
                lineToRelative(-10.21f, 5.11f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, -7.16f)
                lineToRelative(16f, -8f)
                arcTo(4f, 4f, 0f, false, true, 108f, 120f)
                close()
                moveToRelative(60f, 28f)
                lineToRelative(-24f, 32f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -6.4f)
                lineToRelative(28.78f, -38.37f)
                arcTo(11.88f, 11.88f, 0f, false, false, 164f, 136f)
                arcToRelative(12f, 12f, 0f, false, false, -22.4f, -6f)
                arcToRelative(4f, 4f, 0f, false, true, -6.92f, -4f)
                arcTo(20f, 20f, 0f, false, true, 172f, 136f)
                arcTo(19.79f, 19.79f, 0f, false, true, 168f, 148f)
                close()
            }
        }.build()
        return _Calendar!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar: ImageVector? = null
