package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guitar16: ImageVector
    get() {
        if (_Guitar16 != null) {
            return _Guitar16!!
        }
        _Guitar16 = ImageVector.Builder(
            name = "Guitar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.91f, 5.84f)
                lineToRelative(1.61f, -1.6f)
                lineToRelative(1.25f, 1.24f)
                lineToRelative(-1.61f, 1.6f)
                lineToRelative(0.09f, 0.1f)
                curveToRelative(0.8f, 0.8f, 0.59f, 2.17f, -0.43f, 2.68f)
                lineToRelative(-0.5f, 0.25f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.15f, 0.32f)
                verticalLineToRelative(0.04f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, -1.07f, 2.81f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -4.7f, -0.33f)
                lineToRelative(-0.35f, -0.35f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -0.33f, -4.7f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 2.8f, -1.08f)
                lineToRelative(0.05f, 0.01f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.33f, -0.16f)
                lineToRelative(0.24f, -0.48f)
                arcToRelative(1.67f, 1.67f, 0f, false, true, 2.68f, -0.44f)
                lineToRelative(0.1f, 0.1f)
                close()
                moveTo(6.3f, 9.71f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, -1.42f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                close()
                moveToRelative(6.19f, -4.94f)
                lineToRelative(-1.25f, -1.25f)
                lineToRelative(0.69f, -0.68f)
                curveToRelative(0.18f, -0.19f, 0.49f, -0.19f, 0.68f, 0f)
                lineToRelative(0.56f, 0.57f)
                curveToRelative(0.19f, 0.18f, 0.19f, 0.49f, 0f, 0.67f)
                lineToRelative(-0.68f, 0.69f)
                close()
            }
        }.build()
        return _Guitar16!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar16: ImageVector? = null
