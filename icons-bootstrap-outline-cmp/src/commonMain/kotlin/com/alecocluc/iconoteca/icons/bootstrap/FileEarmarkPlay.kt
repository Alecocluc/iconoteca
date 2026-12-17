package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.FileEarmarkPlay: ImageVector
    get() {
        if (_FileEarmarkPlay != null) {
            return _FileEarmarkPlay!!
        }
        _FileEarmarkPlay = ImageVector.Builder(
            name = "FileEarmarkPlay",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.883f)
                verticalLineToRelative(4.234f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.757f, 0.429f)
                lineToRelative(3.528f, -2.117f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.858f)
                lineTo(6.757f, 6.454f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.757f, 0.43f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14f)
                verticalLineTo(4.5f)
                lineTo(9.5f, 0f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                moveTo(9.5f, 3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 4.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.5f)
                close()
            }
        }.build()
        return _FileEarmarkPlay!!
    }

@Suppress("ObjectPropertyName")
private var _FileEarmarkPlay: ImageVector? = null
