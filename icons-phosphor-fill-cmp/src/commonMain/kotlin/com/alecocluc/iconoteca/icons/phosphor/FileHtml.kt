package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileHtml: ImageVector
    get() {
        if (_FileHtml != null) {
            return _FileHtml!!
        }
        _FileHtml = ImageVector.Builder(
            name = "FileHtml",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 112f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, false, 216f, 112f)
                close()
                moveTo(152f, 88f)
                verticalLineTo(44f)
                lineToRelative(44f, 44f)
                close()
                moveToRelative(-24f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 128f, 152f)
                close()
                moveToRelative(-56f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(40f)
                verticalLineToRelative(20f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(56f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(176f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(220f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(12f)
                arcTo(8f, 8f, 0f, false, true, 248f, 208f)
                close()
                moveToRelative(-48f, -56f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(180.88f)
                lineToRelative(-9.14f, 15.24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.72f, 0f)
                lineTo(152f, 180.88f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 14.86f, -4.12f)
                lineTo(168f, 176.45f)
                lineToRelative(17.14f, -28.57f)
                arcTo(8f, 8f, 0f, false, true, 200f, 152f)
                close()
            }
        }.build()
        return _FileHtml!!
    }

@Suppress("ObjectPropertyName")
private var _FileHtml: ImageVector? = null
