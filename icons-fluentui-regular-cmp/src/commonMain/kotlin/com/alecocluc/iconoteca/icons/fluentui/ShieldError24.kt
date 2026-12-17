package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldError24: ImageVector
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
                moveTo(4.5f, 6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 7.5f, -2.8f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 7.5f, 2.8f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.26f, -2.45f, 7.38f, -7.5f, 9.44f)
                curveToRelative(-5.05f, -2.06f, -7.5f, -5.18f, -7.5f, -9.44f)
                verticalLineTo(6.48f)
                close()
                moveToRelative(8.24f, 1.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.1f)
                verticalLineToRelative(6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-6.6f)
                close()
                moveTo(12f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _ShieldError24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError24: ImageVector? = null
