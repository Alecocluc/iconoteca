package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Eye32: ImageVector
    get() {
        if (_Eye32 != null) {
            return _Eye32!!
        }
        _Eye32 = ImageVector.Builder(
            name = "Eye32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 24f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(0f, -11f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(13.5f, 5f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.5f, -0.39f)
                curveTo(28.9f, 17.18f, 26.47f, 7f, 16f, 7f)
                reflectiveCurveTo(3.09f, 17.18f, 2.99f, 17.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.22f)
                curveTo(2.04f, 17.28f, 4.73f, 6f, 16f, 6f)
                reflectiveCurveToRelative(13.96f, 11.27f, 13.99f, 11.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, 0.6f)
                lineToRelative(-0.11f, 0.01f)
                close()
            }
        }.build()
        return _Eye32!!
    }

@Suppress("ObjectPropertyName")
private var _Eye32: ImageVector? = null
