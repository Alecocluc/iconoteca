package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Signpost: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 112f)
                lineToRelative(-36f, 40f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(204f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 106.65f)
                lineToRelative(-36f, -40f)
                arcTo(8f, 8f, 0f, false, false, 204f, 64f)
                horizontalLineTo(136f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineToRelative(68f)
                arcToRelative(8f, 8f, 0f, false, false, 5.95f, -2.65f)
                lineToRelative(36f, -40f)
                arcTo(8f, 8f, 0f, false, false, 246f, 106.65f)
                close()
                moveTo(200.44f, 144f)
                horizontalLineTo(40f)
                verticalLineTo(80f)
                horizontalLineTo(200.44f)
                lineToRelative(28.8f, 32f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
