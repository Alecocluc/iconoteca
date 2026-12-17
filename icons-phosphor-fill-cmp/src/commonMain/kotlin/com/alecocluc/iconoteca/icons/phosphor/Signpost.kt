package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Signpost: ImageVector
    get() {
        if (_Signpost != null) {
            return _Signpost!!
        }
        _Signpost = ImageVector.Builder(
            name = "Signpost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 117.35f)
                lineToRelative(-36f, 40f)
                arcTo(8f, 8f, 0f, false, true, 204f, 160f)
                horizontalLineTo(136f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 40f, 64f)
                horizontalLineToRelative(80f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(64f)
                horizontalLineToRelative(68f)
                arcTo(8f, 8f, 0f, false, true, 210f, 66.65f)
                lineToRelative(36f, 40f)
                arcTo(8f, 8f, 0f, false, true, 246f, 117.35f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
