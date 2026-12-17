package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRightOff24: ImageVector
    get() {
        if (_HandRightOff24 != null) {
            return _HandRightOff24!!
        }
        _HandRightOff24 = ImageVector.Builder(
            name = "HandRightOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6.06f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-4.3f, -4.3f)
                lineToRelative(-0.11f, 0.12f)
                curveToRelative(-0.62f, 0.71f, -1.14f, 1.5f, -1.56f, 2.34f)
                lineToRelative(-0.14f, 0.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.9f, 1.8f)
                horizontalLineTo(9.53f)
                arcToRelative(3f, 3f, 0f, false, true, -2.63f, -1.46f)
                curveTo(6.17f, 19.26f, 5f, 16.94f, 5f, 14.75f)
                verticalLineTo(6.06f)
                close()
                moveToRelative(3f, 3f)
                lineToRelative(-1f, -1f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9.06f)
                close()
                moveToRelative(2f, -2.24f)
                lineToRelative(-2f, -2f)
                verticalLineToRelative(-0.57f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2.57f)
                close()
                moveToRelative(3f, 3f)
                lineToRelative(-2f, -2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6.82f)
                close()
                moveToRelative(5.38f, 5.38f)
                lineToRelative(-4.45f, -4.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.07f, -0.25f)
                verticalLineTo(4.25f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.77f)
                curveToRelative(0.38f, -0.21f, 0.84f, -0.4f, 1.36f, -0.5f)
                curveToRelative(0.68f, -0.14f, 1.45f, -0.22f, 2.09f, -0.14f)
                curveToRelative(0.3f, 0.04f, 0.66f, 0.12f, 0.96f, 0.31f)
                curveToRelative(0.33f, 0.22f, 0.59f, 0.58f, 0.59f, 1.06f)
                curveToRelative(0f, 0.23f, -0.1f, 0.45f, -0.29f, 0.6f)
                lineToRelative(-2.2f, 1.7f)
                lineToRelative(-0.13f, 0.15f)
                close()
            }
        }.build()
        return _HandRightOff24!!
    }

@Suppress("ObjectPropertyName")
private var _HandRightOff24: ImageVector? = null
