package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedMultiple16: ImageVector
    get() {
        if (_ProhibitedMultiple16 != null) {
            return _ProhibitedMultiple16!!
        }
        _ProhibitedMultiple16 = ImageVector.Builder(
            name = "ProhibitedMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.82f, 3.82f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.79f, -0.49f)
                lineTo(3.33f, 9.61f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0.49f, -5.8f)
                close()
                moveToRelative(0.57f, 6.85f)
                lineToRelative(6.28f, -6.28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.28f, 6.28f)
                close()
                moveToRelative(6.85f, -7.91f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(14f, 7f)
                arcToRelative(7f, 7f, 0f, false, true, -8.4f, 6.86f)
                arcToRelative(6f, 6f, 0f, false, false, 8.26f, -8.26f)
                curveToRelative(0.1f, 0.46f, 0.14f, 0.92f, 0.14f, 1.4f)
                close()
            }
        }.build()
        return _ProhibitedMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple16: ImageVector? = null
