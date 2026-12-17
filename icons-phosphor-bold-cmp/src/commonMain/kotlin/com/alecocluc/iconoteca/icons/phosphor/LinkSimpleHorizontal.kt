package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkSimpleHorizontal: ImageVector
    get() {
        if (_LinkSimpleHorizontal != null) {
            return _LinkSimpleHorizontal!!
        }
        _LinkSimpleHorizontal = ImageVector.Builder(
            name = "LinkSimpleHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 116f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(24f, 48f)
                horizontalLineTo(64f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(64f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, 120f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(88f, -96f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, -120f)
                close()
            }
        }.build()
        return _LinkSimpleHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontal: ImageVector? = null
