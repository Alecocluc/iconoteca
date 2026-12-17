package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenProhibited16: ImageVector
    get() {
        if (_PenProhibited16 != null) {
            return _PenProhibited16!!
        }
        _PenProhibited16 = ImageVector.Builder(
            name = "PenProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.44f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-7.4f, 7.4f)
                curveToRelative(-0.18f, 0.18f, -0.32f, 0.4f, -0.4f, 0.64f)
                lineToRelative(-0.91f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.63f)
                lineToRelative(2.74f, -0.91f)
                curveToRelative(0.24f, -0.08f, 0.46f, -0.22f, 0.65f, -0.4f)
                lineToRelative(0.06f, -0.06f)
                arcTo(5.53f, 5.53f, 0f, false, true, 10.5f, 5f)
                curveToRelative(0.38f, 0f, 0.74f, 0.04f, 1.1f, 0.11f)
                lineToRelative(0.84f, -0.84f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _PenProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited16: ImageVector? = null
