package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSuperscript20: ImageVector
    get() {
        if (_TextSuperscript20 != null) {
            return _TextSuperscript20!!
        }
        _TextSuperscript20 = ImageVector.Builder(
            name = "TextSuperscript20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.33f, 3.25f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.29f, -0.58f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(2.12f, 2.12f, 0f, false, true, 3.88f, -1.17f)
                curveToRelative(0.42f, 0.64f, 0.42f, 1.46f, -0.04f, 2.24f)
                curveToRelative(-0.23f, 0.4f, -0.55f, 0.69f, -0.84f, 0.92f)
                lineToRelative(-0.44f, 0.32f)
                lineToRelative(-0.06f, 0.05f)
                lineToRelative(-0.33f, 0.23f)
                curveToRelative(-0.14f, 0.1f, -0.25f, 0.2f, -0.35f, 0.3f)
                horizontalLineToRelative(1.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.64f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.05f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -1.16f, 0.69f, -1.8f, 1.27f, -2.25f)
                lineTo(14.9f, 5f)
                lineToRelative(0.06f, -0.04f)
                lineToRelative(0.37f, -0.28f)
                curveToRelative(0.23f, -0.18f, 0.38f, -0.34f, 0.48f, -0.5f)
                curveToRelative(0.21f, -0.36f, 0.14f, -0.57f, 0.08f, -0.66f)
                arcToRelative(0.64f, 0.64f, 0f, false, false, -0.55f, -0.26f)
                close()
                moveTo(9.5f, 10f)
                lineToRelative(2.85f, -3.33f)
                curveToRelative(0.13f, -0.56f, 0.39f, -1f, 0.67f, -1.36f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.68f, -0.93f)
                lineTo(8.5f, 8.85f)
                lineTo(4.35f, 4f)
                arcTo(0.75f, 0.75f, 0f, true, false, 3.22f, 5f)
                lineTo(7.52f, 10f)
                lineToRelative(-4.3f, 5.01f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.13f, 0.98f)
                lineToRelative(4.15f, -4.84f)
                lineTo(12.64f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.14f, -0.98f)
                lineTo(9.48f, 10f)
                close()
            }
        }.build()
        return _TextSuperscript20!!
    }

@Suppress("ObjectPropertyName")
private var _TextSuperscript20: ImageVector? = null
