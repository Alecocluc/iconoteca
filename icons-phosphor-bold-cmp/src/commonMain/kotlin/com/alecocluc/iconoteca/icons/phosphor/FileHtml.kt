package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileHtml: ImageVector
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
                moveTo(128f, 152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(28f)
                arcTo(12f, 12f, 0f, false, true, 128f, 152f)
                close()
                moveTo(56f, 140f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                horizontalLineTo(36f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 56f, 140f)
                close()
                moveToRelative(188f, 56f)
                horizontalLineToRelative(-4f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-44.8f, -55.56f)
                arcToRelative(12f, 12f, 0f, false, false, -13.49f, 5.39f)
                lineTo(172f, 168.68f)
                lineToRelative(-13.71f, -22.85f)
                arcTo(12f, 12f, 0f, false, false, 136f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(195.32f)
                lineToRelative(1.71f, 2.85f)
                arcToRelative(12f, 12f, 0f, false, false, 20.58f, 0f)
                lineToRelative(1.71f, -2.85f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 199.2f, 140.44f)
                close()
                moveTo(208f, 120f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineToRelative(-4f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(44f)
                horizontalLineTo(60f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 56f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.52f)
                lineToRelative(56f, 56f)
                arcTo(12f, 12f, 0f, false, true, 220f, 88f)
                verticalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 208f, 120f)
                close()
                moveTo(183f, 80f)
                lineTo(160f, 57f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _FileHtml!!
    }

@Suppress("ObjectPropertyName")
private var _FileHtml: ImageVector? = null
