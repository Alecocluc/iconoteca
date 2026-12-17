package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSuperscript24: ImageVector
    get() {
        if (_TextSuperscript24 != null) {
            return _TextSuperscript24!!
        }
        _TextSuperscript24 = ImageVector.Builder(
            name = "TextSuperscript24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.74f, 3.75f)
                curveToRelative(-0.4f, 0f, -0.74f, 0.36f, -0.74f, 0.77f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(2.78f, 2.78f, 0f, false, true, 5.1f, -1.54f)
                curveToRelative(0.54f, 0.84f, 0.54f, 1.92f, -0.06f, 2.94f)
                curveToRelative(-0.3f, 0.52f, -0.72f, 0.9f, -1.1f, 1.2f)
                curveToRelative(-0.2f, 0.16f, -0.39f, 0.3f, -0.57f, 0.42f)
                lineToRelative(-0.08f, 0.06f)
                lineToRelative(-0.42f, 0.3f)
                curveToRelative(-0.16f, 0.13f, -0.3f, 0.24f, -0.41f, 0.35f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -1.52f, 0.9f, -2.37f, 1.66f, -2.94f)
                lineToRelative(0.48f, -0.35f)
                lineToRelative(0.08f, -0.05f)
                lineToRelative(0.48f, -0.35f)
                curveToRelative(0.3f, -0.24f, 0.5f, -0.44f, 0.62f, -0.66f)
                curveToRelative(0.27f, -0.46f, 0.18f, -0.71f, 0.1f, -0.83f)
                arcToRelative(0.81f, 0.81f, 0f, false, false, -0.68f, -0.32f)
                close()
                moveTo(11.32f, 12f)
                lineToRelative(4.4f, -5.13f)
                curveToRelative(0.13f, -0.2f, 0.27f, -0.38f, 0.42f, -0.54f)
                arcTo(2f, 2f, 0f, false, true, 15f, 4.63f)
                lineToRelative(-5f, 5.83f)
                lineToRelative(-5.24f, -6.11f)
                arcToRelative(1f, 1f, 0f, true, false, -1.52f, 1.3f)
                lineTo(8.68f, 12f)
                lineToRelative(-5.44f, 6.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1.52f, 1.3f)
                lineTo(10f, 13.54f)
                lineToRelative(5.24f, 6.11f)
                arcToRelative(1f, 1f, 0f, false, false, 1.52f, -1.3f)
                lineTo(11.32f, 12f)
                close()
            }
        }.build()
        return _TextSuperscript24!!
    }

@Suppress("ObjectPropertyName")
private var _TextSuperscript24: ImageVector? = null
