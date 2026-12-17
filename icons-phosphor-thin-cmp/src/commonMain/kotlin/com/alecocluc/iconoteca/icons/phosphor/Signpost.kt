package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Signpost: ImageVector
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
                moveTo(243f, 109.32f)
                lineToRelative(-36f, -40f)
                arcTo(4f, 4f, 0f, false, false, 204f, 68f)
                horizontalLineTo(132f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(156f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -1.32f)
                lineToRelative(36f, -40f)
                arcTo(4f, 4f, 0f, false, false, 243f, 109.32f)
                close()
                moveTo(202.22f, 148f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(202.22f)
                lineToRelative(32.4f, 36f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
