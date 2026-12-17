package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldError24: ImageVector
    get() {
        if (_ShieldError24 != null) {
            return _ShieldError24!!
        }
        _ShieldError24 = ImageVector.Builder(
            name = "ShieldError24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 5f)
                curveToRelative(-2.66f, 0f, -5.26f, -0.94f, -7.8f, -2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.9f, 0f)
                curveTo(9.01f, 4.05f, 6.41f, 5f, 3.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(11f)
                curveToRelative(0f, 5f, 2.96f, 8.68f, 8.73f, 10.95f)
                curveToRelative(0.17f, 0.07f, 0.37f, 0.07f, 0.54f, 0f)
                curveTo(18.04f, 19.68f, 21f, 16f, 21f, 11f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-9f, 2.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(14.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.63f)
                close()
                moveTo(12f, 18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ShieldError24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError24: ImageVector? = null
