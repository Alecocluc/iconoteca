package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pill28: ImageVector
    get() {
        if (_Pill28 != null) {
            return _Pill28!!
        }
        _Pill28 = ImageVector.Builder(
            name = "Pill28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.78f, 20.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(8.74f, 21.2f)
                curveToRelative(-0.4f, 0.4f, -1.07f, 0.4f, -1.48f, 0f)
                lineToRelative(-0.48f, -0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(0.48f, 0.48f)
                curveToRelative(1f, 1f, 2.6f, 1f, 3.6f, 0f)
                lineToRelative(1.98f, -1.98f)
                close()
                moveTo(24.25f, 3.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.47f, 0f)
                lineTo(3.74f, 15.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.5f)
                lineToRelative(12.04f, -12.02f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.49f)
                close()
                moveToRelative(-13.96f, 7.6f)
                lineToRelative(6.36f, 6.36f)
                lineToRelative(-5.49f, 5.48f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, -6.36f)
                lineToRelative(5.49f, -5.48f)
                close()
                moveToRelative(12.9f, -0.18f)
                lineToRelative(-5.48f, 5.48f)
                lineToRelative(-6.36f, -6.36f)
                lineToRelative(5.49f, -5.48f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 6.36f)
                close()
            }
        }.build()
        return _Pill28!!
    }

@Suppress("ObjectPropertyName")
private var _Pill28: ImageVector? = null
