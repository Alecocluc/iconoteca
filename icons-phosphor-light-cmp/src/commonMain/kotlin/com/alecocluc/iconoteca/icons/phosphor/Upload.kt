package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(136f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(136f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(14f, 14f, 0f, false, true, 238f, 136f)
                close()
                moveTo(84.24f, 76.24f)
                lineTo(122f, 38.49f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(38.49f)
                lineToRelative(37.76f, 37.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                close()
                moveTo(198f, 168f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 198f, 168f)
                close()
            }
        }.build()
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
