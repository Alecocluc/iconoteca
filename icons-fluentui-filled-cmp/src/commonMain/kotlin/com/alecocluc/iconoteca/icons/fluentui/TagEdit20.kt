package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagEdit20: ImageVector
    get() {
        if (_TagEdit20 != null) {
            return _TagEdit20!!
        }
        _TagEdit20 = ImageVector.Builder(
            name = "TagEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, -2f)
                lineTo(11.12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                lineToRelative(0.03f, 0.03f)
                curveToRelative(0f, -0.13f, 0.02f, -0.27f, 0.06f, -0.4f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.49f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, 3.91f, -0.14f)
                verticalLineTo(4.03f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-4.02f, 7.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _TagEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _TagEdit20: ImageVector? = null
