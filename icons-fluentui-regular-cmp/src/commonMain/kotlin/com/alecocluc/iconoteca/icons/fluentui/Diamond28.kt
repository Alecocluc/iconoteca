package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond28: ImageVector
    get() {
        if (_Diamond28 != null) {
            return _Diamond28!!
        }
        _Diamond28 = ImageVector.Builder(
            name = "Diamond28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 2.1f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(9.25f, 9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 5.3f)
                lineToRelative(-9.25f, 9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -5.3f, 0f)
                lineTo(2.1f, 16.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -5.3f)
                lineToRelative(9.25f, -9.25f)
                close()
                moveToRelative(4.24f, 1.06f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineToRelative(-9.25f, 9.25f)
                curveToRelative(-0.88f, 0.88f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(9.25f, 9.25f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(9.25f, -9.25f)
                curveToRelative(0.88f, -0.88f, 0.88f, -2.3f, 0f, -3.18f)
                lineTo(15.6f, 3.16f)
                close()
            }
        }.build()
        return _Diamond28!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond28: ImageVector? = null
