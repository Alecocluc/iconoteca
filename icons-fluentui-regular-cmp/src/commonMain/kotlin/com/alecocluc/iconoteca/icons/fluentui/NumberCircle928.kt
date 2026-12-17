package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle928: ImageVector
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
                moveTo(14f, 24.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, -21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, 21f)
                close()
                moveTo(26f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-12f, 0.5f)
                curveToRelative(-0.98f, 0f, -1.72f, -0.35f, -2.21f, -0.86f)
                arcTo(3.06f, 3.06f, 0f, false, true, 11f, 11.5f)
                arcToRelative(3f, 3f, 0f, true, true, 3f, 3f)
                close()
                moveTo(14f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                curveToRelative(0f, 1.2f, 0.41f, 2.33f, 1.2f, 3.17f)
                curveToRelative(0.8f, 0.84f, 1.94f, 1.33f, 3.3f, 1.33f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.75f, -2.01f)
                verticalLineTo(14f)
                curveToRelative(0f, 1.63f, -0.36f, 3.03f, -1f, 4f)
                arcTo(3.14f, 3.14f, 0f, false, true, 14f, 19.5f)
                curveToRelative(-1.3f, 0f, -2.23f, -0.62f, -2.86f, -1.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.28f, 0.78f)
                arcTo(4.67f, 4.67f, 0f, false, false, 14f, 21f)
                curveToRelative(1.77f, 0f, 3.12f, -0.84f, 4f, -2.17f)
                arcTo(8.8f, 8.8f, 0f, false, false, 19.25f, 14f)
                curveToRelative(0f, -1.8f, -0.32f, -3.52f, -1.15f, -4.82f)
                arcTo(4.6f, 4.6f, 0f, false, false, 14f, 7f)
                close()
            }
        }.build()
        return _NumberCircle928!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle928: ImageVector? = null
