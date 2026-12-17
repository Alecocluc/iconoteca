package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldArrowRight28: ImageVector
    get() {
        if (_ShieldArrowRight28 != null) {
            return _ShieldArrowRight28!!
        }
        _ShieldArrowRight28 = ImageVector.Builder(
            name = "ShieldArrowRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.56f, 2.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, 0f)
                arcToRelative(20.3f, 20.3f, 0f, false, false, 3.9f, 2.04f)
                curveToRelative(1.8f, 0.73f, 3.92f, 1.32f, 5.9f, 1.32f)
                curveToRelative(0.42f, 0f, 0.76f, 0.34f, 0.76f, 0.75f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.16f, 0f, 0.33f, -0.02f, 0.49f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -9.86f, 11.25f)
                curveToRelative(-0.33f, 0.1f, -0.67f, 0.18f, -1f, 0.24f)
                lineTo(14f, 26f)
                lineToRelative(-0.13f, -0.02f)
                curveToRelative(-2.2f, -0.39f, -4.9f, -1.92f, -7.03f, -4.03f)
                curveTo(4.7f, 19.85f, 3f, 17.03f, 3f, 14f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2f, 0f, 4.1f, -0.59f, 5.91f, -1.32f)
                arcToRelative(20.3f, 20.3f, 0f, false, false, 3.9f, -2.04f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 13f, 0f)
                close()
                moveToRelative(-11f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3f, 3f)
                curveToRelative(0.1f, 0.1f, 0.15f, 0.22f, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(23.29f, 21f)
                horizontalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ShieldArrowRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldArrowRight28: ImageVector? = null
