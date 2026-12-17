package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Send48: ImageVector
    get() {
        if (_Send48 != null) {
            return _Send48!!
        }
        _Send48 = ImageVector.Builder(
            name = "Send48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.26f, 4.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.14f, 2.72f)
                lineToRelative(4f, 12.3f)
                arcTo(2f, 2f, 0f, false, false, 9.7f, 20.6f)
                lineToRelative(15.86f, 2.65f)
                curveToRelative(0.84f, 0.13f, 0.84f, 1.34f, 0f, 1.47f)
                lineTo(9.7f, 27.38f)
                arcToRelative(2f, 2f, 0f, false, false, -1.57f, 1.35f)
                lineTo(4.12f, 41.04f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.14f, 2.71f)
                lineToRelative(35.5f, -17.74f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.02f)
                lineTo(7.26f, 4.24f)
                close()
            }
        }.build()
        return _Send48!!
    }

@Suppress("ObjectPropertyName")
private var _Send48: ImageVector? = null
