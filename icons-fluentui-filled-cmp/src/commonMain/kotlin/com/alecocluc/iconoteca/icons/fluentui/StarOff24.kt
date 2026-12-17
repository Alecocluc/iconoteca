package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOff24: ImageVector
    get() {
        if (_StarOff24 != null) {
            return _StarOff24!!
        }
        _StarOff24 = ImageVector.Builder(
            name = "StarOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.8f, 4.8f)
                lineToRelative(-3.86f, 0.57f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.82f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.95f, 1.42f)
                lineTo(12f, 18.86f)
                lineToRelative(4.72f, 2.48f)
                curveToRelative(0.99f, 0.52f, 2.14f, -0.32f, 1.96f, -1.42f)
                lineToRelative(-0.04f, -0.22f)
                lineToRelative(2.08f, 2.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(18.31f, 8.73f)
                lineToRelative(-3.78f, 3.68f)
                lineToRelative(-8.5f, -8.51f)
                lineToRelative(1.48f, -3.02f)
                curveToRelative(0.5f, -1f, 1.93f, -1f, 2.42f, 0f)
                lineToRelative(2.36f, 4.78f)
                lineToRelative(5.27f, 0.77f)
                curveToRelative(1.1f, 0.16f, 1.55f, 1.52f, 0.75f, 2.3f)
                close()
            }
        }.build()
        return _StarOff24!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff24: ImageVector? = null
