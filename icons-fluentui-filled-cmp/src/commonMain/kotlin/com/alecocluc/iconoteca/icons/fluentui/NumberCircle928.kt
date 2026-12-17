package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle928: ImageVector
    get() {
        if (_NumberCircle928 != null) {
            return _NumberCircle928!!
        }
        _NumberCircle928 = ImageVector.Builder(
            name = "NumberCircle928",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 12.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 0.87f, 0.3f, 1.61f, 0.79f, 2.14f)
                curveToRelative(0.5f, 0.51f, 1.23f, 0.86f, 2.21f, 0.86f)
                close()
                moveTo(14f, 7f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, 4.1f, 2.18f)
                arcTo(9.07f, 9.07f, 0f, false, true, 19.25f, 14f)
                arcTo(8.8f, 8.8f, 0f, false, true, 18f, 18.83f)
                arcTo(4.64f, 4.64f, 0f, false, true, 14f, 21f)
                arcToRelative(4.67f, 4.67f, 0f, false, true, -4.14f, -2.4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.28f, -0.77f)
                arcTo(3.17f, 3.17f, 0f, false, false, 14f, 19.5f)
                curveToRelative(1.23f, 0f, 2.13f, -0.55f, 2.75f, -1.5f)
                curveToRelative(0.64f, -0.97f, 1f, -2.37f, 1f, -4f)
                verticalLineToRelative(-0.01f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 16f)
                curveToRelative(-1.36f, 0f, -2.5f, -0.5f, -3.3f, -1.33f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -1.2f, -3.17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 7f)
                close()
            }
        }.build()
        return _NumberCircle928!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle928: ImageVector? = null
