package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Searxng: ImageVector
    get() {
        if (_Searxng != null) {
            return _Searxng!!
        }
        _Searxng = ImageVector.Builder(
            name = "Searxng",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.716f, 17.261f)
                lineToRelative(6.873f, 6.582f)
                lineTo(24f, 20.282f)
                lineToRelative(-6.824f, -6.536f)
                arcToRelative(9.11f, 9.11f, 0f, false, false, 1.143f, -4.43f)
                curveToRelative(0f, -5.055f, -4.105f, -9.159f, -9.16f, -9.159f)
                reflectiveCurveTo(0f, 4.261f, 0f, 9.316f)
                curveToRelative(0f, 5.055f, 4.104f, 9.159f, 9.159f, 9.159f)
                arcToRelative(9.11f, 9.11f, 0f, false, false, 4.557f, -1.214f)
                close()
                moveTo(9.159f, 2.773f)
                arcToRelative(6.546f, 6.546f, 0f, false, true, 6.543f, 6.543f)
                arcToRelative(6.545f, 6.545f, 0f, false, true, -6.543f, 6.542f)
                arcToRelative(6.545f, 6.545f, 0f, false, true, -6.542f, -6.542f)
                arcToRelative(6.545f, 6.545f, 0f, false, true, 6.542f, -6.543f)
                close()
                moveTo(7.26f, 5.713f)
                arcToRelative(4.065f, 4.065f, 0f, false, true, 4.744f, 0.747f)
                arcToRelative(4.064f, 4.064f, 0f, false, true, 0.707f, 4.749f)
                lineToRelative(1.157f, 0.611f)
                arcToRelative(5.376f, 5.376f, 0f, false, false, -0.935f, -6.282f)
                arcToRelative(5.377f, 5.377f, 0f, false, false, -6.274f, -0.987f)
                lineToRelative(0.601f, 1.162f)
                close()
            }
        }.build()
        return _Searxng!!
    }

@Suppress("ObjectPropertyName")
private var _Searxng: ImageVector? = null
