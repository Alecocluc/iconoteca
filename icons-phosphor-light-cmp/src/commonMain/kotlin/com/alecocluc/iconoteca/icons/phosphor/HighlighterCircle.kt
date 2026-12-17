package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HighlighterCircle: ImageVector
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
                moveTo(200.12f, 55.87f)
                arcTo(102f, 102f, 0f, true, false, 55.88f, 200.12f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.87f)
                close()
                moveTo(94f, 211.37f)
                verticalLineTo(152f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(59.37f)
                arcToRelative(90.49f, 90.49f, 0f, false, true, -68f, 0f)
                close()
                moveTo(146f, 138f)
                horizontalLineTo(110f)
                verticalLineTo(99.71f)
                lineToRelative(36f, -18f)
                close()
                moveToRelative(45.64f, 53.64f)
                horizontalLineToRelative(0f)
                arcTo(90.93f, 90.93f, 0f, false, true, 174f, 205.39f)
                verticalLineTo(152f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineToRelative(-2f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -8.68f, -5.37f)
                lineToRelative(-48f, 24f)
                arcTo(6f, 6f, 0f, false, false, 98f, 96f)
                verticalLineToRelative(42f)
                horizontalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(53.39f)
                arcToRelative(90.93f, 90.93f, 0f, false, true, -17.64f, -13.75f)
                arcToRelative(90f, 90f, 0f, true, true, 127.28f, 0f)
                close()
            }
        }.build()
        return _HighlighterCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterCircle: ImageVector? = null
