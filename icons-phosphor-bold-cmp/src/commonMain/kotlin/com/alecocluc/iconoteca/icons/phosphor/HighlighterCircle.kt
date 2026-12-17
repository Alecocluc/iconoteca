package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HighlighterCircle: ImageVector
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
                moveTo(204.37f, 51.59f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.11f, 108.11f, 0f, false, false, 204.37f, 51.59f)
                close()
                moveTo(140f, 136f)
                horizontalLineTo(116f)
                verticalLineTo(111.39f)
                lineToRelative(24f, -12f)
                close()
                moveToRelative(-40f, 71.25f)
                verticalLineTo(160f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(47.25f)
                arcToRelative(84.73f, 84.73f, 0f, false, true, -56f, 0f)
                close()
                moveToRelative(87.4f, -19.84f)
                arcToRelative(84.53f, 84.53f, 0f, false, true, -7.4f, 6.55f)
                verticalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -16f, -19.6f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -17.37f, -10.73f)
                lineToRelative(-48f, 24f)
                arcTo(12f, 12f, 0f, false, false, 92f, 104f)
                verticalLineToRelative(32.41f)
                arcTo(20f, 20f, 0f, false, false, 76f, 156f)
                verticalLineToRelative(38f)
                arcToRelative(84.53f, 84.53f, 0f, false, true, -7.4f, -6.55f)
                arcToRelative(84f, 84f, 0f, true, true, 118.8f, 0f)
                close()
            }
        }.build()
        return _HighlighterCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterCircle: ImageVector? = null
