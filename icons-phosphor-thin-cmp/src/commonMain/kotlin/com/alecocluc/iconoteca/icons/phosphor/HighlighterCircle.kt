package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HighlighterCircle: ImageVector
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
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveTo(92f, 212.7f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(60.7f)
                arcToRelative(92.42f, 92.42f, 0f, false, true, -72f, 0f)
                close()
                moveTo(148f, 140f)
                horizontalLineTo(108f)
                verticalLineTo(98.47f)
                lineToRelative(40f, -20f)
                close()
                moveToRelative(45.05f, 53.05f)
                arcTo(92f, 92f, 0f, false, true, 172f, 208.83f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -5.79f, -3.58f)
                lineToRelative(-48f, 24f)
                arcTo(4f, 4f, 0f, false, false, 100f, 96f)
                verticalLineToRelative(44f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56.83f)
                arcToRelative(92f, 92f, 0f, true, true, 109.05f, -15.78f)
                close()
            }
        }.build()
        return _HighlighterCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterCircle: ImageVector? = null
