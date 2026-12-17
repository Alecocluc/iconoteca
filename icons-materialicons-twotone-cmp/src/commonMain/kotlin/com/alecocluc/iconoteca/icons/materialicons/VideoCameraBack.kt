package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VideoCameraBack: ImageVector
    get() {
        if (_VideoCameraBack != null) {
            return _VideoCameraBack!!
        }
        _VideoCameraBack = ImageVector.Builder(
            name = "VideoCameraBack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 18f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(3.38f, -5.17f)
                lineTo(9f, 15f)
                lineToRelative(2.62f, -3.5f)
                lineTo(15f, 16f)
                horizontalLineTo(5f)
                lineToRelative(2.38f, -3.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.62f, 11.5f)
                lineTo(9f, 15f)
                lineToRelative(-1.62f, -2.17f)
                lineTo(5f, 16f)
                horizontalLineToRelative(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.48f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.48f)
                lineToRelative(4f, 3.98f)
                verticalLineToRelative(-11f)
                lineToRelative(-4f, 3.98f)
                close()
                moveTo(16f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _VideoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraBack: ImageVector? = null
