package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NewspaperClipping: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                lineToRelative(32f, -16f)
                lineToRelative(32f, 16f)
                lineToRelative(32f, -16f)
                lineToRelative(32f, 16f)
                lineToRelative(32f, -16f)
                lineToRelative(32f, 16f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveTo(112f, 160f)
                horizontalLineTo(64f)
                verticalLineTo(96f)
                horizontalLineToRelative(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.15f)
                lineTo(64f, 208.94f)
                lineToRelative(28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(128f, 208.94f)
                lineToRelative(28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(192f, 208.94f)
                lineToRelative(28.42f, 14.21f)
                arcTo(8f, 8f, 0f, false, false, 232f, 216f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 163.06f)
                lineToRelative(-20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(160f, 207.06f)
                lineToRelative(-28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(96f, 207.06f)
                lineTo(67.58f, 192.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(40f, 203.06f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
                moveTo(136f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(144f)
                arcTo(8f, 8f, 0f, false, true, 136f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(144f)
                arcTo(8f, 8f, 0f, false, true, 136f, 144f)
                close()
                moveTo(64f, 168f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, false, 64f, 168f)
                close()
                moveToRelative(8f, -64f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(48f)
                horizontalLineTo(72f)
                close()
            }
        }.build()
        return _NewspaperClipping!!
    }

@Suppress("ObjectPropertyName")
private var _NewspaperClipping: ImageVector? = null
