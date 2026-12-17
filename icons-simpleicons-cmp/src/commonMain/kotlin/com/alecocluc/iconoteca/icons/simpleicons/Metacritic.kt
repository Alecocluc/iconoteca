package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Metacritic: ImageVector
    get() {
        if (_Metacritic != null) {
            return _Metacritic!!
        }
        _Metacritic = ImageVector.Builder(
            name = "Metacritic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 0f)
                arcTo(12f, 12f, 0f, true, false, 24f, 12f)
                verticalLineToRelative(-0.014f)
                arcTo(12f, 12f, 0f, false, false, 11.99f, 0f)
                close()
                moveToRelative(-0.055f, 2.564f)
                arcToRelative(9.399f, 9.399f, 0f, false, true, 9.407f, 9.389f)
                verticalLineToRelative(0.01f)
                arcToRelative(9.399f, 9.399f, 0f, true, true, -9.408f, -9.399f)
                close()
                moveToRelative(-1.61f, 17.198f)
                lineToRelative(2.046f, -2.046f)
                lineToRelative(-3.94f, -3.94f)
                curveToRelative(-0.165f, -0.166f, -0.345f, -0.373f, -0.442f, -0.608f)
                curveToRelative(-0.221f, -0.47f, -0.318f, -1.203f, 0.221f, -1.742f)
                curveToRelative(0.664f, -0.664f, 1.548f, -0.387f, 2.406f, 0.47f)
                lineToRelative(3.788f, 3.788f)
                lineToRelative(2.046f, -2.046f)
                lineToRelative(-3.954f, -3.954f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -0.456f, -0.622f)
                curveToRelative(-0.263f, -0.539f, -0.25f, -1.216f, 0.235f, -1.7f)
                curveToRelative(0.677f, -0.678f, 1.562f, -0.429f, 2.544f, 0.553f)
                lineToRelative(3.677f, 3.677f)
                lineToRelative(2.046f, -2.046f)
                lineToRelative(-3.982f, -3.982f)
                curveToRelative(-2.018f, -2.018f, -3.912f, -1.949f, -5.212f, -0.65f)
                curveToRelative(-0.498f, 0.499f, -0.802f, 1.024f, -0.954f, 1.618f)
                arcToRelative(4.026f, 4.026f, 0f, false, false, -0.055f, 1.686f)
                lineToRelative(-0.027f, 0.028f)
                curveToRelative(-0.996f, -0.414f, -2.13f, -0.166f, -3f, 0.705f)
                curveToRelative(-1.162f, 1.161f, -1.12f, 2.392f, -0.982f, 3.11f)
                lineToRelative(-0.042f, 0.043f)
                lineToRelative(-1.009f, -0.816f)
                lineToRelative(-1.77f, 1.77f)
                arcToRelative(64.1f, 64.1f, 0f, false, true, 2.213f, 2.1f)
                close()
            }
        }.build()
        return _Metacritic!!
    }

@Suppress("ObjectPropertyName")
private var _Metacritic: ImageVector? = null
