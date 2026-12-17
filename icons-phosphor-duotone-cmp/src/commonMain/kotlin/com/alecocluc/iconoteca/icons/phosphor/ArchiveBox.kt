package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArchiveBox: ImageVector
    get() {
        if (_ArchiveBox != null) {
            return _ArchiveBox!!
        }
        _ArchiveBox = ImageVector.Builder(
            name = "ArchiveBox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 72f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.16f, 68.42f)
                lineToRelative(-16f, -32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 32f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 4.42f)
                lineToRelative(-16f, 32f)
                arcTo(8.08f, 8.08f, 0f, false, false, 32f, 72f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(8.08f, 8.08f, 0f, false, false, 223.16f, 68.42f)
                close()
                moveTo(60.94f, 48f)
                horizontalLineTo(195.06f)
                lineToRelative(8f, 16f)
                horizontalLineTo(52.94f)
                close()
                moveTo(208f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
                moveToRelative(-42.34f, -61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(120f, 164.69f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(18.34f, -18.35f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 146.34f)
                close()
            }
        }.build()
        return _ArchiveBox!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveBox: ImageVector? = null
