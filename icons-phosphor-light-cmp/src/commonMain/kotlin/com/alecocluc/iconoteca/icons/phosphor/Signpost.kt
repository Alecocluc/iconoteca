package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Signpost: ImageVector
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
                moveTo(244.46f, 108f)
                lineToRelative(-36f, -40f)
                arcTo(6f, 6f, 0f, false, false, 204f, 66f)
                horizontalLineTo(134f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(82f)
                verticalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(158f)
                horizontalLineToRelative(70f)
                arcToRelative(6f, 6f, 0f, false, false, 4.46f, -2f)
                lineToRelative(36f, -40f)
                arcTo(6f, 6f, 0f, false, false, 244.46f, 108f)
                close()
                moveToRelative(-43.13f, 38f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(201.33f)
                lineToRelative(30.6f, 34f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
