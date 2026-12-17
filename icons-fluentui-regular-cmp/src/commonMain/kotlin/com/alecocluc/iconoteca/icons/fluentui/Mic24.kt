package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mic24: ImageVector
    get() {
        if (_Mic24 != null) {
            return _Mic24!!
        }
        _Mic24 = ImageVector.Builder(
            name = "Mic24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 11f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(0.5f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -6.25f, 6.73f)
                verticalLineToRelative(2.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.37f)
                arcTo(6.75f, 6.75f, 0f, false, true, 5f, 12.48f)
                verticalLineToRelative(-0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.6f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.03f, 5.25f)
                horizontalLineToRelative(0.72f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.25f, -5.03f)
                verticalLineToRelative(-0.72f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(12f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveToRelative(0f, 1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 6f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 3.5f)
                close()
            }
        }.build()
        return _Mic24!!
    }

@Suppress("ObjectPropertyName")
private var _Mic24: ImageVector? = null
