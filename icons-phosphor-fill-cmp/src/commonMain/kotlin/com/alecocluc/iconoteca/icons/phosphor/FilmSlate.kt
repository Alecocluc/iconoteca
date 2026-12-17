package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FilmSlate: ImageVector
    get() {
        if (_FilmSlate != null) {
            return _FilmSlate!!
        }
        _FilmSlate = ImageVector.Builder(
            name = "FilmSlate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 104f)
                horizontalLineTo(102.09f)
                lineTo(210f, 75.51f)
                arcToRelative(8f, 8f, 0f, false, false, 5.68f, -9.84f)
                lineToRelative(-8.16f, -30f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -19.42f, -11.13f)
                lineTo(35.81f, 64.74f)
                arcToRelative(15.75f, 15.75f, 0f, false, false, -9.7f, 7.4f)
                arcToRelative(15.51f, 15.51f, 0f, false, false, -1.55f, 12f)
                lineTo(32f, 111.56f)
                curveToRelative(0f, 0.14f, 0f, 0.29f, 0f, 0.44f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 216f, 104f)
                close()
                moveTo(136.44f, 54.72f)
                lineTo(164.57f, 71f)
                lineToRelative(-58.9f, 15.55f)
                lineTo(77.55f, 70.27f)
                close()
                moveTo(208f, 200f)
                horizontalLineTo(48f)
                verticalLineTo(120f)
                horizontalLineTo(208f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()
        return _FilmSlate!!
    }

@Suppress("ObjectPropertyName")
private var _FilmSlate: ImageVector? = null
