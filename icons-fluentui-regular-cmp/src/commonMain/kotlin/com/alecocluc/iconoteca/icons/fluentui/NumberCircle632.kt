package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle632: ImageVector
    get() {
        if (_NumberCircle632 != null) {
            return _NumberCircle632!!
        }
        _NumberCircle632 = ImageVector.Builder(
            name = "NumberCircle632",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(14f, -0.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                curveToRelative(0f, 0.95f, 0.32f, 1.75f, 0.85f, 2.32f)
                curveToRelative(0.53f, 0.55f, 1.32f, 0.93f, 2.4f, 0.93f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                curveToRelative(0f, -0.95f, -0.32f, -1.75f, -0.85f, -2.32f)
                arcToRelative(3.19f, 3.19f, 0f, false, false, -2.4f, -0.93f)
                close()
                moveToRelative(0f, 8.5f)
                curveToRelative(-1.6f, 0f, -3.17f, -0.52f, -4.3f, -1.9f)
                curveToRelative(-1.12f, -1.34f, -1.7f, -3.35f, -1.7f, -6.1f)
                curveToRelative(0f, -2.1f, 0.54f, -4.05f, 1.55f, -5.52f)
                arcTo(5.36f, 5.36f, 0f, false, true, 16f, 8f)
                curveToRelative(1.87f, 0f, 3.38f, 0.97f, 4.4f, 2.42f)
                arcToRelative(1f, 1f, 0f, true, true, -1.63f, 1.16f)
                curveTo(18.05f, 10.55f, 17.1f, 10f, 16f, 10f)
                curveToRelative(-1.1f, 0f, -2.08f, 0.57f, -2.8f, 1.62f)
                arcToRelative(7.45f, 7.45f, 0f, false, false, -1.18f, 3.7f)
                arcTo(5.24f, 5.24f, 0f, false, true, 16f, 13.5f)
                curveToRelative(1.58f, 0f, 2.91f, 0.57f, 3.85f, 1.56f)
                arcToRelative(5.3f, 5.3f, 0f, false, true, 1.4f, 3.69f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                close()
            }
        }.build()
        return _NumberCircle632!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle632: ImageVector? = null
