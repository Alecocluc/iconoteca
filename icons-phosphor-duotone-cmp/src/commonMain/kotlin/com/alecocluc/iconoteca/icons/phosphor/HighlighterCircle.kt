package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HighlighterCircle: ImageVector
    get() {
        if (_HighlighterCircle != null) {
            return _HighlighterCircle!!
        }
        _HighlighterCircle = ImageVector.Builder(
            name = "HighlighterCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(195.88f, 195.88f)
                arcTo(95.7f, 95.7f, 0f, false, true, 168f, 215.29f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineToRelative(-8f)
                verticalLineTo(72f)
                lineTo(104f, 96f)
                verticalLineToRelative(48f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(63.29f)
                arcToRelative(96f, 96f, 0f, true, true, 107.88f, -19.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.54f, 54.46f)
                arcTo(104f, 104f, 0f, false, false, 54.46f, 201.54f)
                arcTo(104f, 104f, 0f, false, false, 201.54f, 54.46f)
                close()
                moveTo(96f, 210f)
                verticalLineTo(152f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(58f)
                arcToRelative(88.33f, 88.33f, 0f, false, true, -64f, 0f)
                close()
                moveToRelative(48f, -74f)
                horizontalLineTo(112f)
                verticalLineTo(100.94f)
                lineToRelative(32f, -16f)
                close()
                moveToRelative(46.22f, 54.22f)
                arcTo(88.09f, 88.09f, 0f, false, true, 176f, 201.77f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -11.58f, -7.16f)
                lineToRelative(-48f, 24f)
                arcTo(8f, 8f, 0f, false, false, 96f, 96f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(49.77f)
                arcToRelative(88f, 88f, 0f, true, true, 110.22f, -11.55f)
                close()
            }
        }.build()
        return _HighlighterCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterCircle: ImageVector? = null
