package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SelectionInverse: ImageVector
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
                moveTo(152f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 152f, 216f)
                close()
                moveTo(40f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, false, 40f, 152f)
                close()
                moveToRelative(32f, 56f)
                horizontalLineTo(48f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(224f, 48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(48f)
                arcToRelative(15.87f, 15.87f, 0f, false, false, -10.66f, 4.11f)
                arcToRelative(7.67f, 7.67f, 0f, false, false, -1.23f, 1.23f)
                arcTo(15.87f, 15.87f, 0f, false, false, 32f, 48f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(59.31f)
                lineTo(196.69f, 208f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 10.66f, -4.1f)
                arcToRelative(7.35f, 7.35f, 0f, false, false, 0.65f, -0.59f)
                arcToRelative(6f, 6f, 0f, false, false, 0.58f, -0.65f)
                arcTo(15.87f, 15.87f, 0f, false, false, 224f, 208f)
                close()
            }
        }.build()
        return _SelectionInverse!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionInverse: ImageVector? = null
