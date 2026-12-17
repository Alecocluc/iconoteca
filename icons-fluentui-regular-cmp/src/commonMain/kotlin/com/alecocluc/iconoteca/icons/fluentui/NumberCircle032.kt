package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle032: ImageVector
    get() {
        if (_NumberCircle032 != null) {
            return _NumberCircle032!!
        }
        _NumberCircle032 = ImageVector.Builder(
            name = "NumberCircle032",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(16f, 30f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, -28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                close()
                moveToRelative(-3.5f, -14f)
                curveToRelative(0f, -1.87f, 0.28f, -3.42f, 0.86f, -4.46f)
                arcTo(2.77f, 2.77f, 0f, false, true, 16f, 10f)
                curveToRelative(1.3f, 0f, 2.1f, 0.56f, 2.64f, 1.54f)
                curveToRelative(0.58f, 1.04f, 0.86f, 2.6f, 0.86f, 4.46f)
                curveToRelative(0f, 1.87f, -0.28f, 3.42f, -0.86f, 4.46f)
                arcTo(2.77f, 2.77f, 0f, false, true, 16f, 22f)
                curveToRelative(-1.3f, 0f, -2.1f, -0.56f, -2.64f, -1.54f)
                curveToRelative(-0.58f, -1.04f, -0.86f, -2.6f, -0.86f, -4.46f)
                close()
                moveTo(16f, 8f)
                curveToRelative(-2.08f, 0f, -3.52f, 1f, -4.39f, 2.56f)
                curveTo(10.79f, 12.05f, 10.5f, 14f, 10.5f, 16f)
                curveToRelative(0f, 2f, 0.29f, 3.95f, 1.11f, 5.44f)
                arcTo(4.76f, 4.76f, 0f, false, false, 16f, 24f)
                curveToRelative(2.08f, 0f, 3.52f, -1f, 4.39f, -2.56f)
                curveToRelative(0.82f, -1.49f, 1.11f, -3.44f, 1.11f, -5.44f)
                curveToRelative(0f, -2f, -0.29f, -3.95f, -1.11f, -5.44f)
                arcTo(4.76f, 4.76f, 0f, false, false, 16f, 8f)
                close()
            }
        }.build()
        return _NumberCircle032!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle032: ImageVector? = null
