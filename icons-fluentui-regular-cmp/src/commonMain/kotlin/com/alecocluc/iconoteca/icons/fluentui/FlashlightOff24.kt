package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashlightOff24: ImageVector
    get() {
        if (_FlashlightOff24 != null) {
            return _FlashlightOff24!!
        }
        _FlashlightOff24 = ImageVector.Builder(
            name = "FlashlightOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.53f, 14.47f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(6.03f, 6.03f)
                verticalLineToRelative(1.38f)
                lineTo(3.03f, 15.9f)
                curveToRelative(-0.88f, 0.88f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(1.88f, 1.88f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(5.22f, -5.22f)
                horizontalLineToRelative(1.38f)
                lineToRelative(6.03f, 6.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(9f, 12.06f)
                lineTo(11.94f, 15f)
                lineToRelative(-4.91f, 4.9f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.88f, -1.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineTo(9f, 12.07f)
                close()
                moveToRelative(8.84f, 2.03f)
                lineToRelative(1.57f, -1.56f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-6.88f, -6.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(9.9f, 6.16f)
                lineTo(8.84f, 5.09f)
                lineToRelative(1.57f, -1.56f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(6.88f, 6.88f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-1.57f, 1.57f)
                lineToRelative(-1.06f, -1.07f)
                close()
            }
        }.build()
        return _FlashlightOff24!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff24: ImageVector? = null
