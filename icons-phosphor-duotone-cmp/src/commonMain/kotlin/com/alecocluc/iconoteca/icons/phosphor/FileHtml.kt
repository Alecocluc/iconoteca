package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileHtml: ImageVector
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
                moveTo(128f, 152f)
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
                moveToRelative(-64f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(20f)
                horizontalLineTo(40f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(56f)
                verticalLineToRelative(20f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 64f, 144f)
                close()
                moveToRelative(176f, 56f)
                horizontalLineTo(228f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(20f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-45.86f, -55.71f)
                arcToRelative(8f, 8f, 0f, false, false, -9f, 3.59f)
                lineTo(168f, 176.45f)
                lineToRelative(-17.14f, -28.57f)
                arcTo(8f, 8f, 0f, false, false, 136f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(180.88f)
                lineToRelative(9.14f, 15.24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.72f, 0f)
                lineTo(184f, 180.88f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 194.14f, 144.29f)
                close()
                moveTo(208f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                verticalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 208f, 120f)
                close()
                moveTo(188.69f, 80f)
                lineTo(160f, 51.31f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _FileHtml!!
    }

@Suppress("ObjectPropertyName")
private var _FileHtml: ImageVector? = null
