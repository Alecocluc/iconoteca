package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Signpost: ImageVector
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
                moveTo(248.92f, 104f)
                lineToRelative(-36f, -40f)
                arcTo(12f, 12f, 0f, false, false, 204f, 60f)
                horizontalLineTo(140f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 8.92f, -4f)
                lineToRelative(36f, -40f)
                arcTo(12f, 12f, 0f, false, false, 248.92f, 104f)
                close()
                moveToRelative(-50.26f, 36f)
                horizontalLineTo(44f)
                verticalLineTo(84f)
                horizontalLineTo(198.66f)
                lineToRelative(25.2f, 28f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
