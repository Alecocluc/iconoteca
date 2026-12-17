package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SelectionInverse: ImageVector
    get() {
        if (_SelectionInverse != null) {
            return _SelectionInverse!!
        }
        _SelectionInverse = ImageVector.Builder(
            name = "SelectionInverse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 148f, 216f)
                close()
                moveTo(40f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, false, 40f, 148f)
                close()
                moveToRelative(32f, 64f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(220f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(22.34f)
                lineTo(44f, 49.66f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveToRelative(-12f, -4f)
                horizontalLineTo(49.66f)
                lineTo(212f, 206.34f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, false, 208f, 44f)
                close()
            }
        }.build()
        return _SelectionInverse!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionInverse: ImageVector? = null
