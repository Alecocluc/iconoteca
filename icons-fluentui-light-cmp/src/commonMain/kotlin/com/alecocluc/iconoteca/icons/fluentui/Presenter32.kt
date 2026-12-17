package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Presenter32: ImageVector
    get() {
        if (_Presenter32 != null) {
            return _Presenter32!!
        }
        _Presenter32 = ImageVector.Builder(
            name = "Presenter32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.97f, 16f)
                arcToRelative(1.03f, 1.03f, 0f, false, true, 0.8f, 1.68f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-6.7f, 6.7f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 11f, 26.75f)
                verticalLineToRelative(-2.3f)
                lineToRelative(-6.7f, -6.7f)
                arcTo(1.03f, 1.03f, 0f, false, true, 5.03f, 16f)
                horizontalLineToRelative(21.94f)
                close()
                moveTo(5.03f, 17f)
                arcToRelative(0.03f, 0.03f, 0f, false, false, -0.02f, 0.05f)
                lineToRelative(6.84f, 6.85f)
                curveToRelative(0.1f, 0.09f, 0.15f, 0.22f, 0.15f, 0.35f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(6.84f, -6.85f)
                lineToRelative(0.01f, -0.02f)
                verticalLineToRelative(-0.02f)
                lineToRelative(-0.03f, -0.01f)
                horizontalLineTo(5.03f)
                close()
                moveToRelative(13.22f, -6f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(16f, 2f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16f, 3f)
                close()
            }
        }.build()
        return _Presenter32!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter32: ImageVector? = null
