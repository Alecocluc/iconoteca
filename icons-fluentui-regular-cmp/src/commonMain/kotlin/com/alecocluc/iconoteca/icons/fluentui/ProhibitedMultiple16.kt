package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedMultiple16: ImageVector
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
                moveTo(3.46f, 3.46f)
                arcToRelative(5f, 5f, 0f, false, true, 6.7f, -0.33f)
                lineToRelative(-7.03f, 7.03f)
                arcToRelative(5f, 5f, 0f, false, true, 0.33f, -6.7f)
                close()
                moveToRelative(0.38f, 7.41f)
                lineToRelative(7.03f, -7.03f)
                arcToRelative(5f, 5f, 0f, false, true, -7.03f, 7.03f)
                close()
                moveToRelative(7.4f, -8.11f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(14f, 7f)
                curveToRelative(0f, 1.22f, -0.31f, 2.36f, -0.86f, 3.36f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -2.78f, 2.78f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -4.44f, 0.78f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, -8f)
                curveToRelative(0.05f, 0.35f, 0.08f, 0.71f, 0.08f, 1.08f)
                close()
            }
        }.build()
        return _ProhibitedMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple16: ImageVector? = null
