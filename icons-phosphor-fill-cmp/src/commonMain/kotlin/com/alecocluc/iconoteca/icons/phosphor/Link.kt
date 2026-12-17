package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(128.57f, 189.66f)
                lineToRelative(-5.46f, 5.45f)
                arcToRelative(44f, 44f, 0f, false, true, -62.22f, -62.22f)
                lineToRelative(24f, -24f)
                arcToRelative(44.08f, 44.08f, 0f, false, true, 55.56f, -5.48f)
                arcToRelative(8f, 8f, 0f, false, true, -8.9f, 13.3f)
                arcTo(28f, 28f, 0f, false, false, 96.2f, 120.2f)
                lineToRelative(-24f, 24f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 39.6f)
                lineToRelative(5.45f, -5.46f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(66.54f, -66.55f)
                lineToRelative(-24f, 24f)
                arcToRelative(44.08f, 44.08f, 0f, false, true, -55.56f, 5.48f)
                arcToRelative(8f, 8f, 0f, false, true, 8.9f, -13.3f)
                arcToRelative(28.06f, 28.06f, 0f, false, false, 35.35f, -3.49f)
                lineToRelative(24f, -24f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, -39.6f)
                lineToRelative(-5.45f, 5.46f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(5.46f, -5.45f)
                arcToRelative(44f, 44f, 0f, false, true, 62.22f, 62.22f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
