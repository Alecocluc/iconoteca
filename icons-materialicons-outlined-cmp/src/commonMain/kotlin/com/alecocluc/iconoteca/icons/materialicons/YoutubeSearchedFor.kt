package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.YoutubeSearchedFor: ImageVector
    get() {
        if (_YoutubeSearchedFor != null) {
            return _YoutubeSearchedFor!!
        }
        _YoutubeSearchedFor = ImageVector.Builder(
            name = "YoutubeSearchedFor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.01f, 14f)
                horizontalLineToRelative(-0.8f)
                lineToRelative(-0.27f, -0.27f)
                arcToRelative(6.451f, 6.451f, 0f, false, false, 1.57f, -4.23f)
                curveToRelative(0f, -3.59f, -2.91f, -6.5f, -6.5f, -6.5f)
                reflectiveCurveToRelative(-6.5f, 3f, -6.5f, 6.5f)
                horizontalLineTo(2f)
                lineToRelative(3.84f, 4f)
                lineToRelative(4.16f, -4f)
                horizontalLineTo(6.51f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                arcToRelative(4.507f, 4.507f, 0f, false, true, -6.32f, 4.12f)
                lineTo(7.71f, 15.1f)
                arcToRelative(6.474f, 6.474f, 0f, false, false, 7.52f, -0.67f)
                lineToRelative(0.27f, 0.27f)
                verticalLineToRelative(0.79f)
                lineToRelative(5.01f, 4.99f)
                lineTo(22f, 19f)
                lineToRelative(-4.99f, -5f)
                close()
            }
        }.build()
        return _YoutubeSearchedFor!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeSearchedFor: ImageVector? = null
