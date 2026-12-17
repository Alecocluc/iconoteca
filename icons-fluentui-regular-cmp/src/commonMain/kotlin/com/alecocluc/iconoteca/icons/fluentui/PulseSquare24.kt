package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PulseSquare24: ImageVector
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
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(3.56f, 3.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.08f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(2.38f, 5.95f)
                lineToRelative(1f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.57f, -0.41f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(15.71f)
                lineToRelative(-1.54f, 3.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, 0.04f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-2.33f, -5.83f)
                lineToRelative(-1.04f, 2.36f)
                curveToRelative(-0.1f, 0.24f, -0.32f, 0.4f, -0.57f, 0.44f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.48f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(1.5f)
                lineToRelative(1.56f, -3.55f)
                close()
            }
        }.build()
        return _PulseSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _PulseSquare24: ImageVector? = null
