package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Reward24: ImageVector
    get() {
        if (_Reward24 != null) {
            return _Reward24!!
        }
        _Reward24 = ImageVector.Builder(
            name = "Reward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 2f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.04f)
                curveToRelative(0f, 1.03f, -0.57f, 1.97f, -1.48f, 2.44f)
                lineToRelative(-6.28f, 3.28f)
                arcToRelative(5f, 5f, 0f, true, true, -4.48f, 0f)
                lineTo(3.48f, 9.23f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 6.79f)
                verticalLineTo(3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(12f, 13.48f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(3.5f, -9.98f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(6.66f)
                lineToRelative(3.38f, 1.77f)
                curveToRelative(0.08f, 0.04f, 0.16f, 0.04f, 0.24f, 0f)
                lineToRelative(3.38f, -1.77f)
                verticalLineTo(3.5f)
                close()
                moveTo(7f, 3.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(3.04f)
                curveToRelative(0f, 0.47f, 0.26f, 0.9f, 0.67f, 1.11f)
                lineTo(7f, 9.38f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(13.25f, 0f)
                horizontalLineTo(17f)
                verticalLineToRelative(5.88f)
                lineToRelative(2.83f, -1.48f)
                curveToRelative(0.41f, -0.22f, 0.67f, -0.64f, 0.67f, -1.1f)
                verticalLineTo(3.74f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
            }
        }.build()
        return _Reward24!!
    }

@Suppress("ObjectPropertyName")
private var _Reward24: ImageVector? = null
