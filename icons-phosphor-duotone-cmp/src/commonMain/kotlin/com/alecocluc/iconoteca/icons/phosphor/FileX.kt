package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileX: ImageVector
    get() {
        if (_FileX != null) {
            return _FileX!!
        }
        _FileX = ImageVector.Builder(
            name = "FileX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
                moveTo(200f, 216f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                close()
                moveToRelative(-42.34f, -82.34f)
                lineTo(139.31f, 152f)
                lineToRelative(18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 163.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(116.69f, 152f)
                lineTo(98.34f, 133.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 140.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _FileX!!
    }

@Suppress("ObjectPropertyName")
private var _FileX: ImageVector? = null
