package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarEmphasis24: ImageVector
    get() {
        if (_StarEmphasis24 != null) {
            return _StarEmphasis24!!
        }
        _StarEmphasis24 = ImageVector.Builder(
            name = "StarEmphasis24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.21f, 3.1f)
                curveToRelative(-0.5f, -1f, -1.93f, -1f, -2.42f, 0f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.82f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.95f, 1.42f)
                lineTo(12f, 18.86f)
                lineToRelative(4.72f, 2.48f)
                curveToRelative(0.99f, 0.52f, 2.14f, -0.32f, 1.96f, -1.42f)
                lineToRelative(-0.9f, -5.25f)
                lineToRelative(3.81f, -3.72f)
                curveToRelative(0.8f, -0.78f, 0.36f, -2.14f, -0.75f, -2.3f)
                lineToRelative(-5.27f, -0.77f)
                lineTo(13.2f, 3.1f)
                close()
                moveToRelative(-12.05f, 0.68f)
                curveToRelative(-0.25f, 0.32f, -0.2f, 0.8f, 0.12f, 1.06f)
                lineToRelative(2.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.94f, -1.18f)
                lineToRelative(-2.5f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0.12f)
                close()
                moveToRelative(21.68f, 14.44f)
                curveToRelative(0.25f, -0.33f, 0.2f, -0.8f, -0.12f, -1.06f)
                lineToRelative(-2.5f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.94f, 1.18f)
                lineToRelative(2.5f, 2f)
                curveToRelative(0.32f, 0.25f, 0.8f, 0.2f, 1.06f, -0.12f)
                close()
                moveTo(1.28f, 17.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.94f, 1.18f)
                lineToRelative(2.5f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.94f, -1.18f)
                lineToRelative(-2.5f, 2f)
                close()
                moveTo(22.84f, 3.78f)
                curveToRelative(0.25f, 0.32f, 0.2f, 0.8f, -0.12f, 1.06f)
                lineToRelative(-2.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -1.18f)
                lineToRelative(2.5f, -2f)
                curveToRelative(0.32f, -0.25f, 0.8f, -0.2f, 1.06f, 0.12f)
                close()
            }
        }.build()
        return _StarEmphasis24!!
    }

@Suppress("ObjectPropertyName")
private var _StarEmphasis24: ImageVector? = null
