package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSuperscript24: ImageVector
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
                moveTo(18.74f, 3.5f)
                curveToRelative(-0.55f, 0f, -0.99f, 0.5f, -0.99f, 1.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, 4.64f, -1.4f)
                curveToRelative(0.49f, 0.75f, 0.5f, 1.72f, -0.06f, 2.67f)
                curveToRelative(-0.29f, 0.48f, -0.67f, 0.85f, -1.05f, 1.14f)
                curveToRelative(-0.18f, 0.15f, -0.37f, 0.28f, -0.55f, 0.41f)
                lineToRelative(-0.08f, 0.06f)
                lineToRelative(-0.43f, 0.3f)
                curveToRelative(-0.36f, 0.28f, -0.62f, 0.52f, -0.78f, 0.8f)
                horizontalLineToRelative(2.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -1.4f, 0.82f, -2.18f, 1.56f, -2.74f)
                lineToRelative(0.48f, -0.34f)
                lineToRelative(0.07f, -0.05f)
                lineToRelative(0.5f, -0.37f)
                curveToRelative(0.3f, -0.24f, 0.53f, -0.47f, 0.68f, -0.72f)
                curveToRelative(0.3f, -0.53f, 0.23f, -0.89f, 0.09f, -1.1f)
                arcToRelative(1.06f, 1.06f, 0f, false, false, -0.9f, -0.43f)
                close()
                moveToRelative(-3.48f, 1.21f)
                curveToRelative(0.06f, 0.56f, 0.38f, 1.04f, 0.85f, 1.32f)
                lineTo(10.99f, 12f)
                lineToRelative(5.58f, 6.51f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.14f, 0.98f)
                lineTo(10f, 13.15f)
                lineTo(4.57f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, -0.98f)
                lineTo(9.01f, 12f)
                lineTo(3.43f, 5.49f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.14f, -0.98f)
                lineTo(10f, 10.85f)
                lineToRelative(5.26f, -6.14f)
                close()
            }
        }.build()
        return _TextSuperscript24!!
    }

@Suppress("ObjectPropertyName")
private var _TextSuperscript24: ImageVector? = null
