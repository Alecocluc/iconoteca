package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FilmStrip: ImageVector
    get() {
        if (_FilmStrip != null) {
            return _FilmStrip!!
        }
        _FilmStrip = ImageVector.Builder(
            name = "FilmStrip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveTo(38f, 86f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(84f)
                horizontalLineTo(38f)
                close()
                moveToRelative(96f, -12f)
                verticalLineTo(54f)
                horizontalLineToRelative(36f)
                verticalLineTo(74f)
                close()
                moveToRelative(-12f, 0f)
                horizontalLineTo(86f)
                verticalLineTo(54f)
                horizontalLineToRelative(36f)
                close()
                moveToRelative(0f, 108f)
                verticalLineToRelative(20f)
                horizontalLineTo(86f)
                verticalLineTo(182f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(20f)
                horizontalLineTo(134f)
                close()
                moveToRelative(0f, -12f)
                verticalLineTo(86f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(84f)
                close()
                moveTo(218f, 56f)
                verticalLineTo(74f)
                horizontalLineTo(182f)
                verticalLineTo(54f)
                horizontalLineToRelative(34f)
                arcTo(2f, 2f, 0f, false, true, 218f, 56f)
                close()
                moveTo(40f, 54f)
                horizontalLineTo(74f)
                verticalLineTo(74f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
                moveTo(38f, 200f)
                verticalLineTo(182f)
                horizontalLineTo(74f)
                verticalLineToRelative(20f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                close()
                moveToRelative(178f, 2f)
                horizontalLineTo(182f)
                verticalLineTo(182f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
            }
        }.build()
        return _FilmStrip!!
    }

@Suppress("ObjectPropertyName")
private var _FilmStrip: ImageVector? = null
