package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye48: ImageVector
    get() {
        if (_Eye48 != null) {
            return _Eye48!!
        }
        _Eye48 = ImageVector.Builder(
            name = "Eye48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.56f, 26.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.38f, -0.76f)
                curveTo(43.85f, 25.1f, 38.84f, 10f, 24f, 10f)
                curveTo(9.16f, 10f, 4.15f, 25.1f, 4.06f, 25.37f)
                curveToRelative(-0.21f, 0.66f, 0.15f, 1.36f, 0.81f, 1.57f)
                curveToRelative(0.66f, 0.21f, 1.36f, -0.15f, 1.57f, -0.81f)
                curveToRelative(0.18f, -0.56f, 4.51f, -13.63f, 17.56f, -13.63f)
                curveToRelative(13.05f, 0f, 17.38f, 13.07f, 17.56f, 13.63f)
                close()
                moveTo(17.5f, 27f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(6.5f, -9f)
                arcToRelative(9f, 9f, 0f, true, false, 0f, 18f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -18f)
                close()
            }
        }.build()
        return _Eye48!!
    }

@Suppress("ObjectPropertyName")
private var _Eye48: ImageVector? = null
