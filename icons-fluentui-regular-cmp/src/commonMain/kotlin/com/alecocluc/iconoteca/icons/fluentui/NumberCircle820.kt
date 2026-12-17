package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle820: ImageVector
    get() {
        if (_NumberCircle820 != null) {
            return _NumberCircle820!!
        }
        _NumberCircle820 = ImageVector.Builder(
            name = "NumberCircle820",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-8f, 7f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -3.5f)
                curveToRelative(0.86f, 0f, 1.5f, 0.65f, 1.5f, 1.38f)
                curveToRelative(0f, 0.72f, -0.64f, 1.37f, -1.5f, 1.37f)
                reflectiveCurveTo(8.5f, 8.6f, 8.5f, 7.87f)
                curveToRelative(0f, -0.72f, 0.64f, -1.37f, 1.5f, -1.37f)
                close()
                moveToRelative(1.57f, 3.22f)
                curveToRelative(0.56f, -0.43f, 0.93f, -1.09f, 0.93f, -1.85f)
                arcTo(2.44f, 2.44f, 0f, false, false, 10f, 5.5f)
                arcToRelative(2.44f, 2.44f, 0f, false, false, -2.5f, 2.38f)
                curveToRelative(0f, 0.75f, 0.37f, 1.41f, 0.93f, 1.84f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, -1.18f, 2.15f)
                arcTo(2.69f, 2.69f, 0f, false, false, 10f, 14.5f)
                curveToRelative(1.5f, 0f, 2.75f, -1.15f, 2.75f, -2.63f)
                curveToRelative(0f, -0.9f, -0.47f, -1.68f, -1.18f, -2.15f)
                close()
                moveToRelative(-1.57f, 0.53f)
                curveToRelative(1f, 0f, 1.75f, 0.75f, 1.75f, 1.63f)
                curveToRelative(0f, 0.87f, -0.76f, 1.62f, -1.75f, 1.62f)
                curveToRelative(-1f, 0f, -1.75f, -0.75f, -1.75f, -1.63f)
                curveToRelative(0f, -0.87f, 0.76f, -1.62f, 1.75f, -1.62f)
                close()
            }
        }.build()
        return _NumberCircle820!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle820: ImageVector? = null
