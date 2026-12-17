package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadAloud20: ImageVector
    get() {
        if (_ReadAloud20 != null) {
            return _ReadAloud20!!
        }
        _ReadAloud20 = ImageVector.Builder(
            name = "ReadAloud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.84f, 2.14f)
                curveToRelative(0.2f, -0.36f, 0.66f, -0.5f, 1.02f, -0.3f)
                arcToRelative(9.94f, 9.94f, 0f, false, true, 5.39f, 8.08f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0.16f)
                arcToRelative(8.45f, 8.45f, 0f, false, false, -4.6f, -6.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.3f, -1.02f)
                close()
                moveTo(8.7f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0f)
                lineToRelative(-4.5f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.56f)
                lineToRelative(1.45f, -3.53f)
                horizontalLineToRelative(4.72f)
                lineToRelative(1.45f, 3.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.56f)
                lineToRelative(-4.5f, -11f)
                close()
                moveToRelative(1.06f, 6.53f)
                horizontalLineToRelative(-3.5f)
                lineTo(8f, 6.48f)
                lineToRelative(1.75f, 4.27f)
                close()
                moveToRelative(2.62f, -6.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, 1.3f)
                curveToRelative(1.52f, 0.87f, 2.4f, 2.4f, 2.63f, 3.96f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, -0.22f)
                arcToRelative(6.92f, 6.92f, 0f, false, false, -3.37f, -5.04f)
                close()
            }
        }.build()
        return _ReadAloud20!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud20: ImageVector? = null
