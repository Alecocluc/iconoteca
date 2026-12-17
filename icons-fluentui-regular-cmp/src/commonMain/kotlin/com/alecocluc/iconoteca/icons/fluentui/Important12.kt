package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important12: ImageVector
    get() {
        if (_Important12 != null) {
            return _Important12!!
        }
        _Important12 = ImageVector.Builder(
            name = "Important12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.28f, 2.98f)
                arcToRelative(1.73f, 1.73f, 0f, true, true, 3.44f, 0f)
                lineToRelative(-0.58f, 4.03f)
                arcToRelative(1.15f, 1.15f, 0f, false, true, -2.28f, 0f)
                lineToRelative(-0.58f, -4.03f)
                close()
                moveToRelative(2.45f, -0.14f)
                arcToRelative(0.73f, 0.73f, 0f, true, false, -1.46f, 0f)
                lineToRelative(0.58f, 4.03f)
                arcToRelative(0.15f, 0.15f, 0f, false, false, 0.3f, 0f)
                lineToRelative(0.58f, -4.03f)
                close()
                moveTo(6f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Important12!!
    }

@Suppress("ObjectPropertyName")
private var _Important12: ImageVector? = null
