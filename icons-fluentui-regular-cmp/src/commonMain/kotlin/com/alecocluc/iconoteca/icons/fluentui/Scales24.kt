package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scales24: ImageVector
    get() {
        if (_Scales24 != null) {
            return _Scales24!!
        }
        _Scales24 = ImageVector.Builder(
            name = "Scales24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.04f)
                lineToRelative(2.73f, 6.72f)
                curveToRelative(0.04f, 0.09f, 0.06f, 0.18f, 0.06f, 0.28f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                curveToRelative(0f, -0.1f, 0.02f, -0.2f, 0.06f, -0.28f)
                lineToRelative(2.73f, -6.72f)
                horizontalLineToRelative(-5.04f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(4f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-12f)
                horizontalLineTo(6.21f)
                lineToRelative(2.73f, 6.72f)
                curveToRelative(0.04f, 0.09f, 0.06f, 0.18f, 0.06f, 0.28f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                curveToRelative(0f, -0.1f, 0.02f, -0.2f, 0.06f, -0.28f)
                lineTo(4.79f, 4.5f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 3.75f)
                close()
                moveToRelative(3.5f, 15f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(0.85f, -6.5f)
                horizontalLineToRelative(-3.7f)
                arcToRelative(2f, 2f, 0f, false, false, 3.7f, 0f)
                close()
                moveToRelative(-0.22f, -1.5f)
                lineTo(5.5f, 6.74f)
                lineToRelative(-1.63f, 4.01f)
                horizontalLineToRelative(3.26f)
                close()
                moveTo(18.5f, 13.5f)
                arcToRelative(2f, 2f, 0f, false, false, 1.85f, -1.25f)
                horizontalLineToRelative(-3.7f)
                arcToRelative(2f, 2f, 0f, false, false, 1.85f, 1.25f)
                close()
                moveToRelative(-1.63f, -2.75f)
                horizontalLineToRelative(3.26f)
                lineTo(18.5f, 6.74f)
                lineToRelative(-1.63f, 4.01f)
                close()
            }
        }.build()
        return _Scales24!!
    }

@Suppress("ObjectPropertyName")
private var _Scales24: ImageVector? = null
