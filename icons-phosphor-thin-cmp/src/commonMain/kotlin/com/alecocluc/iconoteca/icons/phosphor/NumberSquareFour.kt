package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareFour: ImageVector
    get() {
        if (_NumberSquareFour != null) {
            return _NumberSquareFour!!
        }
        _NumberSquareFour = ImageVector.Builder(
            name = "NumberSquareFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-48f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(148f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(148f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -3.79f, -5.27f)
                lineToRelative(24f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 7.58f, 2.54f)
                lineTo(101.55f, 140f)
                horizontalLineTo(140f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 164f, 144f)
                close()
            }
        }.build()
        return _NumberSquareFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFour: ImageVector? = null
