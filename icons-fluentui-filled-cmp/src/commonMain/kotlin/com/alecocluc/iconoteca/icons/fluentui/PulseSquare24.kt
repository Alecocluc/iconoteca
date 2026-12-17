package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PulseSquare24: ImageVector
    get() {
        if (_PulseSquare24 != null) {
            return _PulseSquare24!!
        }
        _PulseSquare24 = ImageVector.Builder(
            name = "PulseSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-6.6f, 4.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.34f, 0.08f)
                lineTo(8.26f, 11.5f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.1f)
                curveToRelative(0.26f, -0.05f, 0.48f, -0.21f, 0.58f, -0.45f)
                lineToRelative(1.04f, -2.36f)
                lineToRelative(2.33f, 5.83f)
                lineToRelative(0.05f, 0.1f)
                curveToRelative(0.3f, 0.5f, 1.05f, 0.5f, 1.32f, -0.04f)
                lineTo(15.71f, 13f)
                horizontalLineTo(17.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.57f, 0.41f)
                lineToRelative(-1f, 2f)
                lineToRelative(-2.38f, -5.94f)
                lineToRelative(-0.05f, -0.1f)
                close()
            }
        }.build()
        return _PulseSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _PulseSquare24: ImageVector? = null
