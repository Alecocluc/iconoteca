package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.OfficeChair: ImageVector
    get() {
        if (_OfficeChair != null) {
            return _OfficeChair!!
        }
        _OfficeChair = ImageVector.Builder(
            name = "OfficeChair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 136f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -7.92f, -9.13f)
                lineToRelative(13.72f, -96f)
                arcTo(8f, 8f, 0f, false, true, 93.72f, 24f)
                horizontalLineToRelative(68.56f)
                arcToRelative(8f, 8f, 0f, false, true, 7.92f, 6.87f)
                lineToRelative(13.72f, 96f)
                arcTo(8f, 8f, 0f, false, true, 176f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(223.33f)
                arcTo(48.08f, 48.08f, 0f, false, true, 176f, 176f)
                horizontalLineTo(136f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(216f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(24f)
                verticalLineTo(176f)
                horizontalLineTo(80f)
                arcToRelative(48.08f, 48.08f, 0f, false, true, -47.33f, -40f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(96f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 248f, 128f)
                close()
                moveTo(67.91f, 138.48f)
                arcToRelative(16f, 16f, 0f, false, true, -3.75f, -12.74f)
                lineToRelative(13.72f, -96f)
                arcTo(16.08f, 16.08f, 0f, false, true, 93.72f, 16f)
                horizontalLineToRelative(68.56f)
                arcToRelative(16.08f, 16.08f, 0f, false, true, 15.84f, 13.74f)
                lineToRelative(13.72f, 96f)
                arcTo(16f, 16f, 0f, false, true, 176f, 144f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 67.91f, 138.48f)
                close()
                moveTo(80f, 128f)
                horizontalLineToRelative(96f)
                lineTo(162.28f, 32f)
                horizontalLineTo(93.71f)
                close()
            }
        }.build()
        return _OfficeChair!!
    }

@Suppress("ObjectPropertyName")
private var _OfficeChair: ImageVector? = null
