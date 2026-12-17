package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOff28: ImageVector
    get() {
        if (_StarOff28 != null) {
            return _StarOff28!!
        }
        _StarOff28 = ImageVector.Builder(
            name = "StarOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(6.3f, 6.3f)
                lineToRelative(-4.53f, 0.66f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.47f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.03f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(5.38f, 2.83f)
                curveToRelative(1.07f, 0.56f, 2.3f, -0.34f, 2.1f, -1.52f)
                lineToRelative(-0.08f, -0.49f)
                lineToRelative(3.32f, 3.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(7.57f, 5.44f)
                lineToRelative(9.67f, 9.68f)
                lineToRelative(-0.06f, -0.39f)
                lineToRelative(4.35f, -4.24f)
                curveToRelative(0.86f, -0.84f, 0.39f, -2.3f, -0.8f, -2.47f)
                lineToRelative(-6.02f, -0.88f)
                lineToRelative(-2.69f, -5.45f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-1.85f, 3.75f)
                close()
            }
        }.build()
        return _StarOff28!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff28: ImageVector? = null
