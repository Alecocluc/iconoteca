package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MusicVideo: ImageVector
    get() {
        if (_MusicVideo != null) {
            return _MusicVideo!!
        }
        _MusicVideo = ImageVector.Builder(
            name = "MusicVideo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.84f, 16.98f)
                curveToRelative(1.26f, -0.17f, 2.16f, -1.33f, 2.16f, -2.6f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4.51f)
                curveToRelative(-0.46f, -0.35f, -1.02f, -0.54f, -1.66f, -0.51f)
                curveToRelative(-1.11f, 0.07f, -2.09f, 0.92f, -2.3f, 2.02f)
                arcToRelative(2.512f, 2.512f, 0f, false, false, 2.8f, 2.96f)
                close()
            }
        }.build()
        return _MusicVideo!!
    }

@Suppress("ObjectPropertyName")
private var _MusicVideo: ImageVector? = null
