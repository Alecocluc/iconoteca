package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CornersOut: ImageVector
    get() {
        if (_CornersOut != null) {
            return _CornersOut!!
        }
        _CornersOut = ImageVector.Builder(
            name = "CornersOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                verticalLineTo(88f)
                lineTo(168f, 48f)
                close()
                moveTo(48f, 208f)
                horizontalLineTo(88f)
                lineTo(48f, 168f)
                close()
                moveToRelative(160f, 0f)
                verticalLineTo(168f)
                lineToRelative(-40f, 40f)
                close()
                moveTo(48f, 88f)
                lineTo(88f, 48f)
                horizontalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(40f, 40f)
                arcTo(8f, 8f, 0f, false, false, 216f, 88f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(-8f, 28.69f)
                lineTo(187.31f, 56f)
                horizontalLineTo(200f)
                close()
                moveTo(53.66f, 162.34f)
                arcTo(8f, 8f, 0f, false, false, 40f, 168f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(56f, 200f)
                verticalLineTo(187.31f)
                lineTo(68.69f, 200f)
                close()
                moveToRelative(155.06f, -39.39f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-40f, 40f)
                arcTo(8f, 8f, 0f, false, false, 168f, 216f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 211.06f, 160.61f)
                close()
                moveTo(200f, 200f)
                horizontalLineTo(187.31f)
                lineTo(200f, 187.31f)
                close()
                moveTo(88f, 40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 88f, 40f)
                close()
                moveTo(56f, 68.69f)
                verticalLineTo(56f)
                horizontalLineTo(68.69f)
                close()
            }
        }.build()
        return _CornersOut!!
    }

@Suppress("ObjectPropertyName")
private var _CornersOut: ImageVector? = null
