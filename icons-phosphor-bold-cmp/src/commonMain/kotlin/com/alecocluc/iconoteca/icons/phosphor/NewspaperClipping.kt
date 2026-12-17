package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NewspaperClipping: ImageVector
    get() {
        if (_NewspaperClipping != null) {
            return _NewspaperClipping!!
        }
        _NewspaperClipping = ImageVector.Builder(
            name = "NewspaperClipping",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 17.37f, 10.73f)
                lineTo(64f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(128f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(192f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcTo(12f, 12f, 0f, false, false, 236f, 216f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 160.58f)
                lineToRelative(-14.63f, -7.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(160f, 202.58f)
                lineToRelative(-26.63f, -13.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(96f, 202.58f)
                lineTo(69.37f, 189.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(44f, 196.58f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(136f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(148f)
                arcTo(12f, 12f, 0f, false, true, 136f, 108f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(148f)
                arcTo(12f, 12f, 0f, false, true, 136f, 148f)
                close()
                moveTo(72f, 172f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 96f)
                verticalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, false, 72f, 172f)
                close()
                moveToRelative(12f, -64f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(40f)
                horizontalLineTo(84f)
                close()
            }
        }.build()
        return _NewspaperClipping!!
    }

@Suppress("ObjectPropertyName")
private var _NewspaperClipping: ImageVector? = null
